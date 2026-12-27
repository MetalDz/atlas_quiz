package com.example.data

import com.example.model.AppLanguage
import com.example.model.LabCellValue
import com.example.model.LabCellValue.NumberValue
import com.example.model.LabCellValue.TextValue
import com.example.model.LabDefinition
import com.example.model.LabEvaluation
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sqrt

object AtlasLabEngine {

    private val integerFieldRegex = Regex(
        "1 أو 0|سنوات|مرات تركيب|^يوم السداد|^أجل|^وحدات$|^عدد قطع|^كمية الطلب|^المستلم|كمية الفاتورة|^حد طلب|^عدد باقي|^مستخدمون|طلبات ضائعة|طلبات أنقذت|^عقود$"
    )
    private val timeLimitRegex = Regex("سنوات|مرات تركيب")

    private val thousandsCommaRegex = Regex("^-?\\d{1,3}(,\\d{3})+(\\.\\d+)?$")

    fun isIntegerField(fieldLabel: String): Boolean = integerFieldRegex.containsMatchIn(fieldLabel)

    private fun check(
        condition: Boolean,
        language: AppLanguage,
        arMsg: String = "راجع التسلسل والكميات. لا يجوز أن يتجاوز الجزء الإجمالي.",
        enMsg: String = "Review sequence and quantities. A part cannot exceed the total.",
        frMsg: String = "Vérifiez la séquence et les quantités. Une partie ne peut dépasser le total."
    ) {
        if (!condition) {
            val msg = when (language) {
                AppLanguage.AR -> arMsg
                AppLanguage.EN -> enMsg
                AppLanguage.FR -> frMsg
            }
            throw IllegalArgumentException(msg)
        }
    }

    private fun pos(language: AppLanguage, vararg values: Double) {
        check(
            values.all { it > 0.0 },
            language,
            "المقام أو الأجل أو الكمية المطلوبة يجب أن تكون موجبة.",
            "Denominators, terms, and required quantities must be positive.",
            "Les dénominateurs, durées et quantités requises doivent être positifs."
        )
    }

    private fun pct(a: Double, b: Double, language: AppLanguage): Double {
        pos(language, b)
        return 100.0 * a / b
    }

    private fun pv(p: Double, r: Double, n: Double): Double = p / (1.0 + r / 100.0).pow(n)

    private fun ann(p: Double, r: Double, n: Double): Double =
        if (r != 0.0) (p - pv(p, r, n)) / (r / 100.0) else p * n

    private fun num(v: Double): NumberValue = NumberValue(v)
    private fun txt(s: String, language: AppLanguage): TextValue = TextValue(
        when (language) {
            AppLanguage.AR -> s
            AppLanguage.EN -> AtlasLabsEn.translateOutput(s, AppLanguage.EN)
            AppLanguage.FR -> AtlasLabsFr.translateOutput(s)
        }
    )

    fun evaluate(
        lab: LabDefinition,
        rawTrialInputs: List<Double>,
        language: AppLanguage = AppLanguage.AR
    ): LabEvaluation {
        val localizedLab = AtlasLabs.get(lab.id, language) ?: lab
        val baseOutputs = compute(localizedLab, lab.baseValues, language)
        val trialOutputs = compute(localizedLab, rawTrialInputs, language)
        val changed = rawTrialInputs.indices
            .filter { rawTrialInputs[it] != lab.baseValues[it] }
            .map { localizedLab.fields[it] }
        return LabEvaluation(
            labId = lab.id,
            baseInputs = lab.baseValues,
            trialInputs = rawTrialInputs,
            baseOutputs = baseOutputs,
            trialOutputs = trialOutputs,
            changedFields = changed
        )
    }

    fun compute(
        lab: LabDefinition,
        v: List<Double>,
        language: AppLanguage = AppLanguage.AR
    ): List<LabCellValue> {
        val canonicalLab = AtlasLabs.get(lab.id) ?: lab
        val displayLab = AtlasLabs.get(lab.id, language) ?: canonicalLab
        check(
            v.size == canonicalLab.fields.size,
            language,
            "أدخل قيمة رقمية لكل حقل.",
            "Enter a numeric value for every field.",
            "Saisissez une valeur numérique pour chaque champ."
        )
        canonicalLab.fields.forEachIndexed { j, f ->
            val displayField = displayLab.fields.getOrElse(j) { f }
            val x = v[j]
            check(
                x.isFinite() && abs(x) <= 1e12,
                language,
                "أدخل قيمة رقمية لكل حقل في حدود تريليون.",
                "Enter a finite number within ±1 trillion.",
                "Saisissez un nombre fini inférieur à ±1 000 milliards."
            )
            check(
                x >= 0.0 || f.contains("±"),
                language,
                "الإشارة السالبة غير مسموحة في $displayField",
                "Negative values are not allowed in \"$displayField\".",
                "Les valeurs négatives ne sont pas autorisées dans « $displayField »."
            )
            if (isIntegerField(f)) {
                check(
                    x == floor(x),
                    language,
                    "استعمل عددًا صحيحًا في $displayField",
                    "Use a whole integer in \"$displayField\".",
                    "Utilisez un nombre entier dans « $displayField »."
                )
            }
            if (f.contains("1 أو 0")) {
                check(
                    x == 0.0 || x == 1.0,
                    language,
                    "الاختيار صفر أو واحد في $displayField",
                    "Enter 0 or 1 in \"$displayField\".",
                    "Saisissez 0 ou 1 dans « $displayField »."
                )
            }
            if (f.contains("%")) {
                check(
                    x <= 100.0,
                    language,
                    "النسب في هذه التجربة من 0 إلى 100",
                    "Percentages in this lab must be between 0 and 100.",
                    "Les pourcentages dans ce labo doivent être compris entre 0 et 100."
                )
            }
            if (timeLimitRegex.containsMatchIn(f)) {
                check(
                    x <= 365.0,
                    language,
                    "الحد في المثال 365",
                    "Maximum allowed in this example is 365.",
                    "Le maximum autorisé dans cet exemple est 365."
                )
            }
        }
        val result = dispatch(lab.id, v, language)
        check(
            result.size == canonicalLab.headers.size &&
                result.all { it is TextValue || (it is NumberValue && it.value.isFinite()) },
            language,
            "تعذر الحساب، راجع القيم",
            "Unable to calculate; please review the values.",
            "Calcul impossible ; vérifiez les valeurs saisies."
        )
        return result
    }

    private fun dispatch(id: Int, v: List<Double>, lang: AppLanguage): List<LabCellValue> = when (id) {
        42 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val q = v[3]; val p = v[4]; val d = v[5]; val e = v[6]; val l = v[7]
            pos(lang, q, p)
            val net = q * p * (1.0 - d / 100.0)
            val avail = a + b - c
            val decision = when {
                q > avail -> "نقص مخزون"
                e + net > l -> "مراجعة الائتمان"
                else -> "تحرير دون قيد بيع"
            }
            listOf(num(avail), num(net), num(max(0.0, e + net - l)), txt(decision, lang))
        }
        44 -> {
            val d = v[0]; val m = v[1]; val a = v[2]; val x = v[3]; val y = v[4]; val k = v[5]; val s = v[6]
            val u = pct(d, m, lang)
            val w = pct(d, a, lang)
            fun status(ratio: Double, limit: Double): String = when {
                s == 0.0 -> "معلّق لنقص المصدر"
                k == 0.0 -> "نشاط مستبعد"
                ratio <= limit -> "عبر شرط النسبة"
                else -> "تجاوز الحد"
            }
            listOf(num(u), num(w), txt(status(u, x), lang), txt(status(w, y), lang))
        }
        56 -> {
            val a = v[0]; val t = v[1]; val b = v[2]; val c = v[3]; val d = v[4]; val f = v[5]; val k = v[6]; val g = v[7]
            check(c >= b, lang)
            val disc = if (t <= b) a * d / 100.0 else 0.0
            val fee = (a - disc) * f / 100.0
            val expected = a - disc - fee
            listOf(num(disc), num(fee), num(expected), num(k - a + disc + fee), num(max(t - c, 0.0)), num(a + g))
        }
        64 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val r = v[3]; val x = v[4]; val y = v[5]
            val base = a + b - c
            listOf(
                num(base),
                num(max(0.0, base) * r / 100.0),
                num(x - y),
                num(max(0.0, x - y) * r / 100.0),
                txt(if (x < y) "افحص شروط أصل مؤجل" else "افحص الاستثناءات قبل الإثبات", lang)
            )
        }
        65 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val e = v[4]
            check(a >= b && b >= c && c >= d && d >= e, lang)
            listOf(num(a - b), num(b - c), num(c - e), num(d - e), num(pct(e, a, lang)))
        }
        66 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val f = v[4]; val g = v[5]
            pos(lang, a + b, c + d)
            val fa = f * a / (a + b)
            val sa = g * c / (c + d)
            val u = c + fa + sa
            val w = d + f * b / (a + b) + g * d / (c + d)
            listOf(num(fa), num(sa), num(u), num(w), num(c + d + f + g - u - w))
        }
        67 -> {
            val a = v[0]; val p = v[1]; val b = v[2]; val q = v[3]; val c = v[4]; val n = v[5]; val s = v[6]
            pos(lang, a + b)
            check(c <= a + b, lang)
            val k = (a * p + b * q) / (a + b)
            val theo = a + b - c
            val diff = n - theo
            listOf(num(k), num(theo), num(diff), num(diff * k), num(max(0.0, k - s) * n), num(min(k, s) * n))
        }
        68 -> {
            val q = v[0]; val p = v[1]; val d = v[2]; val r = v[3]; val x = v[4]; val k = v[5]
            pos(lang, q)
            val base = q * p * (1.0 - d / 100.0)
            val tax = base * r / 100.0
            val total = base + tax
            check(x <= total, lang)
            listOf(
                num(base),
                num(tax),
                num(total),
                if (k != 0.0) txt("لم يُرحّل", lang) else num(total - x),
                txt(if (k != 0.0) "مكرر موقوف" else "مدين عميل ودائن إيراد وضريبة", lang)
            )
        }
        69 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val r = v[4]
            val ecl = a * b * c / 10000.0
            listOf(num(ecl), num(ecl - d), num(a - ecl), num(a * r / 100.0))
        }
        70 -> {
            val a = v[0]; val f = v[1]; val s = v[2]; val b = v[3]; val c = v[4]; val n = v[5]
            pos(lang, n)
            val x = a + f + s
            val best = when {
                x == b -> "تعادل"
                x < b -> "أ"
                else -> "ب"
            }
            listOf(num((x + c) / n), num((b + c) / n), num(x - b), txt(best, lang))
        }
        71 -> {
            val a = v[0]; val x = v[1]; val y = v[2]; val z = v[3]
            pos(lang, x, y, z)
            listOf(num(a * x), num(a * y), num(a * (y - x)), num(a * (z - y)), num(a * z), num(a * (z - x)))
        }
        72 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val e = v[4]; val r = v[5]; val s = v[6]
            val k = d - max(0.0, d - e) * r / 100.0
            listOf(num(-a - b - c), num(d - e), num(k), num(k + s + c))
        }
        73 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val r = v[3]
            pos(lang, a, c)
            val npv = pv(b, r, 1.0) + pv(c, r, 2.0) - a
            val irr = 100.0 * ((b + sqrt(b * b + 4.0 * a * c)) / (2.0 * a) - 1.0)
            val payback: LabCellValue = when {
                b >= a -> num(a / b)
                b + c >= a -> num(1.0 + (a - b) / c)
                else -> txt("يتجاوز سنتين", lang)
            }
            val verdict = when {
                abs(npv) < 1e-8 -> "تعادل"
                npv > 0.0 -> "قيمة مضافة"
                else -> "قيمة سالبة"
            }
            listOf(num(npv), num(irr), payback, txt(verdict, lang))
        }
        74 -> {
            val a = v[0]; val n = v[1]; val r = v[2]; val p = v[3]; val f = v[4]; val s = v[5]
            pos(lang, n)
            val k = ann(a, r, n)
            listOf(num(k), num(k * r / 100.0), num(a - k * r / 100.0), num(k * (1.0 + r / 100.0) - a), num(p + f + s))
        }
        75 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val e = v[4]; val f = v[5]; val g = v[6]; val h = v[7]
            listOf(num(b - a), num(c - b - d), num(c - d - a), num(0.4 * e + 0.3 * f + 0.2 * g + 0.1 * h))
        }
        76 -> {
            val a = v[0]; val b = v[1]; val p = v[2]; val c = v[3]; val k = v[4]
            check(a >= b, lang)
            val x = max(0.0, p - c)
            listOf(num(a - b), num(p - c), num((a - b) * x), num((a - b) * x + k))
        }
        77 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val p = v[3]; val k = v[4]; val z = v[5]
            check(b <= a, lang)
            val n = min(c, max(0.0, p - k))
            if (z != 0.0) {
                listOf(num(a), num(0.0), num(a - b), num(0.0), num(c))
            } else {
                listOf(num(0.0), num(b), num(0.0), num(n), num(c - n))
            }
        }
        78 -> {
            val a = v[0]; val l = v[1]; val c = v[2]; val w = v[3]; val s = v[4]; val d = v[5]
            listOf(num(a - l), num(c * w / 100.0), num(c * (1.0 - w / 100.0)), num(s - d), num(s - d - c * w / 100.0))
        }
        79 -> {
            val a = v[0]; val b = v[1]; val r = v[2]
            val p1 = pv(a, r, 1.0)
            val p2 = pv(b, r, 2.0)
            listOf(num(p1), num(p2), num(p1 + p2))
        }
        80 -> {
            val p = v[0]; val d = v[1]; val i = v[2]; val a = v[3]; val l = v[4]; val x = v[5]; val y = v[6]; val k = v[7]
            val bfrInc = i + a - l
            val opCf = p + d - bfrInc
            listOf(num(bfrInc), num(opCf), num(opCf + x + y), num(k + opCf + x + y))
        }
        81 -> {
            val p = v[0]; val c = v[1]; val f = v[2]; val k = v[3]; val d = v[4]
            val m = p - c
            val q = min(k, d)
            val be: LabCellValue = if (m > 0.0) num(ceil(f / m)) else txt("هامش غير موجب", lang)
            listOf(num(m), be, num(q), num(q * m - f), txt(if (q * m >= f) "يغطي التكاليف" else "عجز", lang))
        }
        82 -> {
            val a = v[0]; val b = v[1]; val n = v[2]; val r = v[3]
            check(a >= b, lang)
            pos(lang, n, r)
            val k = (a - b) / n
            listOf(num(k), num(k - r), num(pct(k - r, r, lang)), num((k - r) * n))
        }
        83 -> {
            val a = v[0]; val r = v[1]; val n = v[2]; val y = v[3]; val p = v[4]; val s = v[5]; val d = v[6]; val c = v[7]; val b = v[8]
            pos(lang, a, n, p)
            val k = a * r / 100.0
            val ds = b + k
            listOf(
                num(ann(k, y, n) + pv(a, y, n)),
                num(pct(s + d - p, p, lang)),
                num(ds),
                if (ds != 0.0) num(c / ds) else txt("لا استحقاق", lang)
            )
        }
        84 -> {
            val a = v[0]; val b = v[1]; val p = v[2]; val w = v[3]; val u = v[4]; val m = v[5]
            check(a < b, lang)
            pos(lang, u)
            val posLabel = when {
                p > b -> "فوق المقاومة"
                p < a -> "دون الدعم"
                else -> "داخل النطاق"
            }
            val relVol = w / u
            val cond = if (p > b && p > m && relVol >= 1.2) "تحقق وصفي" else "غير مكتمل"
            listOf(txt(posLabel, lang), num(relVol), num(p - m), txt(cond, lang))
        }
        85 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val l = v[3]; val p = v[4]; val k = v[5]
            check(b + c <= a && l <= a, lang)
            val x = min(b, l)
            val y = min(c, l - x)
            val z = max(0.0, l - b - c)
            listOf(num(x), num(y), num(z), num(l - x - y - z), num(k + p * y / 100.0))
        }
        86 -> {
            val n = v[0]; val p = v[1]; val c = v[2]; val g = v[3]; val t = v[4]; val r = v[5]
            listOf(num(n * p * 12.0), num(n * p * 12.0 + c), num(pct(t, g, lang)), num(if (t >= g) t * (1.0 - r / 100.0) else 0.0))
        }
        87 -> {
            val a = v[0]; val b = v[1]; val n = v[2]; val p = v[3]; val q = v[4]; val c = v[5]
            pos(lang, n, q, a - b)
            val nav = (a - b) / n
            listOf(num(nav), num(pct(p - nav, nav, lang)), num(q * nav), num(p * q + c))
        }
        88 -> {
            val a = v[0]; val b = v[1]; val r = v[2]; val x = v[3]; val y = v[4]; val z = v[5]
            val ratio = pct(a, b, lang)
            val prudOk = z != 0.0 && ratio >= r
            val shariahOk = x != 0.0 && y != 0.0
            listOf(
                num(ratio),
                txt(if (prudOk) "اجتاز الفحص الأولي" else "استكمال رقابي", lang),
                txt(if (shariahOk) "مستندات حاضرة" else "نقص مستندي", lang),
                txt(if (prudOk && shariahOk) "عرض على المختص" else "تعليق للمراجعة", lang)
            )
        }
        89 -> {
            val a = v[0]; val b = v[1]; val d = v[2]; val r = v[3]
            pos(lang, a - b)
            val newVal = a * (1.0 - d / 100.0)
            val eq = newVal - b
            listOf(
                num(a / (a - b)),
                num(eq),
                num(pct(eq - a + b, a - b, lang)),
                if (newVal != 0.0) num(pct(eq, newVal, lang)) else txt("انعدام القيمة", lang),
                num(max(0.0, newVal * r / 100.0 - eq))
            )
        }
        90 -> {
            val p = v[0]; val s = v[1]; val n = v[2]; val m = v[3]; val k = v[4]; val h = v[5]; val z = v[6]
            pos(lang, n, m, h)
            val gross = (s - p) * n * m * (if (z != 0.0) 1.0 else -1.0)
            listOf(num(p * n * m), num(gross), num(gross - k), num(pct(gross - k, h, lang)))
        }
        91 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]
            val start = (a + b + c) / 3.0
            val sma = (b + c + d) / 3.0
            listOf(num(start), num(sma), num((start + d) / 2.0), num(d - sma))
        }
        92 -> {
            val diffs = (1 until v.size).map { v[it] - v[it - 1] }.toMutableList()
            val lastDiff = diffs.removeAt(diffs.lastIndex)
            val avgGain = diffs.sumOf { max(0.0, it) } / 5.0
            val avgLoss = diffs.sumOf { max(0.0, -it) } / 5.0
            fun rsi(g: Double, l: Double): LabCellValue =
                if (g + l != 0.0) num(100.0 * g / (g + l)) else txt("ثبات بلا تغير", lang)
            listOf(
                num(avgGain),
                num(avgLoss),
                rsi(avgGain, avgLoss),
                rsi(4.0 * avgGain + max(0.0, lastDiff), 4.0 * avgLoss + max(0.0, -lastDiff))
            )
        }
        93 -> {
            val minCap = v[0]; val minMargin = v[1]; val a = v[2]; val b = v[3]; val c = v[4]; val d = v[5]; val e = v[6]; val f = v[7]; val cComplete = v[8]
            fun screen(cap: Double, margin: Double): String = when {
                cap < minCap -> "رسملة دون الحد"
                margin < minMargin -> "هامش دون الحد"
                else -> "مرشح"
            }
            listOf(
                txt(screen(a, b), lang),
                txt(screen(c, d), lang),
                txt(if (cComplete != 0.0) screen(e, f) else "بيانات ناقصة", lang)
            )
        }
        94 -> {
            val a = v[0]; val q = v[1]; val p = v[2]; val c = v[3]; val f = v[4]; val b = v[5]; val z = v[6]
            pos(lang, q)
            check(q <= a, lang)
            val proceeds = q * p - f
            listOf(num(a - q), num(proceeds - q * c), num(if (z != 0.0) 0.0 else proceeds), num(b + if (z != 0.0) proceeds else 0.0))
        }
        95 -> {
            val a = v[0]; val p = v[1]; val b = v[2]; val c = v[3]; val d = v[4]; val e = v[5]; val restCap = v[6]; val restCount = v[7]
            pos(lang, a, b + d)
            val value = b * c + d * e
            val mcap = a * p
            val totalMcap = mcap + restCap
            listOf(num(mcap), num(b + d), num(value), num(value / (b + d)), num(totalMcap), num(totalMcap / (restCount + 1.0)))
        }
        96 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val e = v[4]; val f = v[5]; val g = v[6]
            val nopat = c - max(0.0, c) * d / 100.0
            val avgCap = (e + f) / 2.0
            val roic = pct(nopat, avgCap, lang)
            listOf(num(a - b), num(nopat), num(avgCap), num(roic), num(roic - g))
        }
        97 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]; val e = v[4]; val k = v[5]
            check(a >= b, lang)
            val netSales = a - b
            val contrib = netSales - c - d
            val alloc = contrib - e
            listOf(num(netSales), num(contrib), num(alloc), num(alloc - k))
        }
        98 -> {
            val a = v[0]; val b = v[1]; val c = v[2]; val d = v[3]
            pos(lang, b + d)
            val total = a * b + c * d
            listOf(num((a + c) / 2.0), num(total / (b + d)), num(total))
        }
        99 -> {
            val a = v[0]; val r = v[1]; val m = v[2]; val n = v[3]; val p = v[4]
            pos(lang, m, n)
            val k = (1.0 + r / 100.0 / m).pow(m * n)
            listOf(num(a * k), num(100.0 * ((1.0 + r / 100.0 / m).pow(m) - 1.0)), num(ann(p, r / m, m * n)), num(a / k))
        }
        100 -> {
            val c = v[0]; val p = v[1]; val valModel = v[2]; val a = v[3]; val b = v[4]; val k = v[5]
            val action = if (a != 0.0 && b != 0.0 && k != 0.0) "الأولوية للسعر المطابق" else "حلّل الأدلة قبل القياس"
            listOf(num(p - c), num(valModel - p), txt(action, lang))
        }
        101 -> {
            val q = v[0]; val p = v[1]; val f = v[2]; val s = v[3]
            listOf(num(q * p), num(q * f), num(q * s), num(q * (s - f)))
        }
        102 -> {
            val q = v[0]; val r = v[1]; val n = v[2]; val p = v[3]; val f = v[4]; val a = v[5]
            pos(lang, q, n, p, f)
            val matched = q == r && r == n && p == f
            val fiori = when {
                !matched -> "تحقيق فرق"
                a != 0.0 -> "مهمة مكتملة"
                else -> "بانتظار اعتماد"
            }
            val dynamics = when {
                r != n -> "فرق استلام"
                q != n -> "فرق طلب"
                p != f -> "فرق سعر"
                else -> "متطابقة"
            }
            val odoo = if (matched && a != 0.0) "جاهزة للترحيل" else "مسودة محجوزة"
            val entry = if (matched && a != 0.0) "مدين وسيط ودائن مورد" else "لا قيد"
            listOf(txt(fiori, lang), txt(dynamics, lang), txt(odoo, lang), num(n * f), txt(entry, lang))
        }
        103 -> {
            val t = v[0]; val a = v[1]; val b = v[2]; val x = v[3]; val y = v[4]; val p = v[5]; val q = v[6]
            pos(lang, x, y)
            check(
                a <= 300.0 && b <= 300.0,
                lang,
                "حد كل منتج 300 لحصر وقت البحث",
                "Max cap per product is 300 to bound search time.",
                "Plafond max. de 300 par produit pour limiter le temps de recherche."
            )
            var bestU = 0
            var bestV = 0
            var bestZ = -1.0
            var feasible = 0
            for (i in 0..a.toInt()) {
                for (j in 0..b.toInt()) {
                    if (i * x + j * y <= t + 1e-9) {
                        feasible++
                        val score = i * p + j * q
                        if (score > bestZ) {
                            bestZ = score
                            bestU = i
                            bestV = j
                        }
                    }
                }
            }
            listOf(num(bestU.toDouble()), num(bestV.toDouble()), num(bestZ), num(t - bestU * x - bestV * y), num(feasible.toDouble()))
        }
        104 -> {
            val a = v[0]; val b = v[1]; val n = v[2]; val l = v[3]
            pos(lang, a)
            val rec: LabCellValue = if (b != 0.0) num(pct(a - b, b, lang)) else txt("غير ممكن من الصفر", lang)
            listOf(num(pct(b - a, a, lang)), rec, num(n * b), num(100.0 - l))
        }
        else -> throw IllegalArgumentException(
            when (lang) {
                AppLanguage.AR -> "مختبر غير معروف: $id"
                AppLanguage.EN -> "Unknown lab: $id"
                AppLanguage.FR -> "Labo inconnu : $id"
            }
        )
    }

    fun lab102PerspectiveNote(
        index: Int,
        inputs: List<Double>,
        trialOutputs: List<LabCellValue>,
        language: AppLanguage = AppLanguage.AR
    ): String {
        val q = inputs[0]; val r = inputs[1]; val n = inputs[2]; val p = inputs[3]; val f = inputs[4]
        val out0 = formatCell(trialOutputs[0])
        val out1 = formatCell(trialOutputs[1])
        val out2 = formatCell(trialOutputs[2])
        val out4 = formatCell(trialOutputs[4])
        val isReady = out2 == "جاهزة للترحيل" || out2 == "Ready to post" || out2 == "Prête à comptab."
        return when (language) {
            AppLanguage.EN -> when (index) {
                0 -> "Review Worklist • $out0. Invoice vs. receipt variance: ${formatNumber(n - r)} units. Confirm owner before toggling approval."
                1 -> "Three-Way Match • $out1. Total diff vs. PO: ${formatNumber(n * f - q * p)}; price diff on invoiced qty: ${formatNumber(n * (f - p))}. Total value may match while a physical shortage remains."
                else -> "Invoice Ledger • $out2. $out4. " + if (isReady) {
                    "Debit = Credit = ${formatNumber(n * f)}."
                } else {
                    "Resolve the source document first, then re-test."
                }
            }
            AppLanguage.FR -> when (index) {
                0 -> "File de révision • $out0. Écart facture / réception : ${formatNumber(n - r)} unités. Confirmez le responsable avant validation."
                1 -> "Contrôle 3 voies • $out1. Écart total vs commande : ${formatNumber(n * f - q * p)} ; écart prix sur qté facturée : ${formatNumber(n * (f - p))}. Le montant peut coïncider malgré un manque physique."
                else -> "Journal factures • $out2. $out4. " + if (isReady) {
                    "Débit = Crédit = ${formatNumber(n * f)}."
                } else {
                    "Corrigez d’abord la pièce source puis retestez."
                }
            }
            AppLanguage.AR -> when (index) {
                0 -> "قائمة المراجع • $out0. الفرق بين الفاتورة والاستلام ${formatNumber(n - r)} وحدة. تحقق من المسؤول قبل تغيير خانة الاعتماد."
                1 -> "المطابقة الثلاثية • $out1. اختلاف القيمة عن الطلب ${formatNumber(n * f - q * p)}، وأثر فرق السعر على الكمية المفوترة ${formatNumber(n * (f - p))}. قد تتطابق القيمة مع بقاء نقص فعلي."
                else -> "دفتر الفواتير • $out2. $out4. " + if (isReady) {
                    "قيمة كل طرف ${formatNumber(n * f)}"
                } else {
                    "عالج المستند المصدر أولًا ثم أعد الاختبار."
                }
            }
        }
    }

    fun formatCell(cell: LabCellValue): String = when (cell) {
        is TextValue -> cell.text
        is NumberValue -> formatNumber(cell.value)
    }

    private val numberFormatLocal = object : ThreadLocal<NumberFormat>() {
        override fun initialValue(): NumberFormat = NumberFormat.getNumberInstance(Locale.US).apply {
            maximumFractionDigits = 4
            minimumFractionDigits = 0
            isGroupingUsed = true
        }
    }

    fun formatNumber(value: Double): String {
        val cleaned = if (abs(value) < 1e-8) 0.0 else value
        return numberFormatLocal.get()!!.format(cleaned)
    }

    fun formatInput(value: Double): String {
        return if (abs(value) < 1e-9) {
            "0"
        } else if (value == floor(value) && abs(value) < 1e12) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }

    fun parseNumber(raw: String): Double? {
        val base = AtlasQuestions.normalizeArabicSearch(raw)
            .replace('٫', '.')
            .replace('٬', ',')
            .replace("−", "-")
            .replace(" ", "")
            .replace("\u00A0", "")
            .trim()
        if (base.isEmpty()) return null
        val normalized = when {
            thousandsCommaRegex.matches(base) -> base.replace(",", "")
            base.count { it == ',' } == 1 && !base.contains('.') -> base.replace(',', '.')
            else -> base
        }
        return normalized.toDoubleOrNull()?.takeIf { it.isFinite() }
    }

    fun buildCsv(lab: LabDefinition, evaluation: LabEvaluation, language: AppLanguage = AppLanguage.AR): String {
        fun esc(s: String): String = "\"${s.replace("\"", "\"\"")}\""
        val localized = AtlasLabs.get(lab.id, language) ?: lab
        val sb = StringBuilder(512).append("\uFEFF")
        sb.appendLine("Question,Field,Base,Trial")
        localized.fields.forEachIndexed { idx, field ->
            sb.appendLine(
                listOf(
                    localized.id.toString(),
                    esc(field),
                    esc(formatInput(evaluation.baseInputs[idx])),
                    esc(formatInput(evaluation.trialInputs[idx]))
                ).joinToString(",")
            )
        }
        localized.headers.forEachIndexed { idx, header ->
            sb.appendLine(
                listOf(
                    localized.id.toString(),
                    esc(header),
                    esc(formatCell(evaluation.baseOutputs[idx])),
                    esc(formatCell(evaluation.trialOutputs[idx]))
                ).joinToString(",")
            )
        }
        return sb.toString()
    }
}
