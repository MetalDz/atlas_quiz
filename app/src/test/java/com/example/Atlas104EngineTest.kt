package com.example

import com.example.data.AtlasLabEngine
import com.example.data.AtlasLabs
import com.example.data.AtlasLabsEn
import com.example.data.AtlasLabsFr
import com.example.data.AtlasQuestions
import com.example.data.AtlasReferences
import com.example.model.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Atlas104EngineTest {

    @Test
    fun allQuestionsAndLabsAreCompleteInAllThreeLanguages() {
        assertEquals(104, AtlasQuestions.all.size)
        assertEquals(44, AtlasLabs.all.size)
        assertTrue(AtlasReferences.all.containsKey("0"))
        assertTrue(AtlasReferences.all.containsKey("81"))

        for (id in 1..104) {
            assertTrue("Missing EN translation for Q$id", AtlasQuestions.hasEnglishTranslation(id))
            assertTrue("Missing FR translation for Q$id", AtlasQuestions.hasFrenchTranslation(id))
            val q = AtlasQuestions.get(id)!!
            assertTrue("Blank EN title for Q$id", AtlasQuestions.titleFor(q, AppLanguage.EN).isNotBlank())
            assertTrue("Empty EN paragraphs for Q$id", AtlasQuestions.paragraphsFor(q, AppLanguage.EN).isNotEmpty())
            assertTrue("Blank FR title for Q$id", AtlasQuestions.titleFor(q, AppLanguage.FR).isNotBlank())
            assertTrue("Empty FR paragraphs for Q$id", AtlasQuestions.paragraphsFor(q, AppLanguage.FR).isNotEmpty())
        }

        AtlasLabs.all.values.forEach { lab ->
            assertTrue("hasLab false for Lab ${lab.id}", AtlasLabs.hasLab(lab.id))
            val en = AtlasLabsEn.byId[lab.id]
            assertNotNull("Missing EN translation for Lab ${lab.id}", en)
            assertEquals("Lab ${lab.id} EN field count mismatch", lab.fields.size, en!!.fields.size)
            assertEquals("Lab ${lab.id} EN header count mismatch", lab.headers.size, en.headers.size)
            val fr = AtlasLabsFr.byId[lab.id]
            assertNotNull("Missing FR translation for Lab ${lab.id}", fr)
            assertEquals("Lab ${lab.id} FR field count mismatch", lab.fields.size, fr!!.fields.size)
            assertEquals("Lab ${lab.id} FR header count mismatch", lab.headers.size, fr.headers.size)
        }
    }

    @Test
    fun all44LabsComputeBaseAndAltInArabicEnglishAndFrench() {
        AtlasLabs.all.values.forEach { lab ->
            listOf(AppLanguage.AR, AppLanguage.EN, AppLanguage.FR).forEach { lang ->
                val baseEval = AtlasLabEngine.evaluate(lab, lab.baseValues, lang)
                assertEquals("Lab ${lab.id} ($lang) base count", lab.headers.size, baseEval.baseOutputs.size)
                val altEval = AtlasLabEngine.evaluate(lab, lab.altValues, lang)
                assertEquals("Lab ${lab.id} ($lang) alt count", lab.headers.size, altEval.trialOutputs.size)
                val csv = AtlasLabEngine.buildCsv(lab, altEval, lang)
                assertTrue("Lab ${lab.id} ($lang) CSV header", csv.contains("Question,Field,Base,Trial"))
            }
        }
    }

    @Test
    fun keyLabsMatchExactPdfReferenceResults() {
        // Lab 42 Base & Alt (PDF p.38)
        val lab42 = AtlasLabs.get(42)!!
        val r42Base = AtlasLabEngine.compute(lab42, lab42.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("80", "6,300", "300", "مراجعة الائتمان"), r42Base)
        val r42Alt = AtlasLabEngine.compute(lab42, lab42.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("80", "6,300", "0", "تحرير دون قيد بيع"), r42Alt)
        val r42EnAlt = AtlasLabEngine.compute(lab42, lab42.altValues, AppLanguage.EN).map { AtlasLabEngine.formatCell(it) }
        assertEquals("Release (no sale entry)", r42EnAlt[3])
        val r42FrAlt = AtlasLabEngine.compute(lab42, lab42.altValues, AppLanguage.FR).map { AtlasLabEngine.formatCell(it) }
        assertEquals("Débloquée (sans écriture)", r42FrAlt[3])

        // Lab 68 Base & Alt (PDF p.41)
        val lab68 = AtlasLabs.get(68)!!
        val r68Base = AtlasLabEngine.compute(lab68, lab68.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("900", "180", "1,080", "580", "مدين عميل ودائن إيراد وضريبة"), r68Base)
        val r68Alt = AtlasLabEngine.compute(lab68, lab68.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals("لم يُرحّل", r68Alt[3])
        assertEquals("مكرر موقوف", r68Alt[4])

        // Lab 73 Base & Alt (PDF p.43)
        val lab73 = AtlasLabs.get(73)!!
        val r73Base = AtlasLabEngine.compute(lab73, lab73.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("4.1322", "13.0662", "1.6667", "قيمة مضافة"), r73Base)
        val r73Alt = AtlasLabEngine.compute(lab73, lab73.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals("-6.0615", r73Alt[0])
        assertEquals("قيمة سالبة", r73Alt[3])

        // Lab 80 Base & Alt (PDF p.47)
        val lab80 = AtlasLabs.get(80)!!
        val r80Base = AtlasLabEngine.compute(lab80, lab80.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("70,500", "-33,500", "-33,500", "116,500"), r80Base)
        val r80Alt = AtlasLabEngine.compute(lab80, lab80.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("30,500", "6,500", "6,500", "156,500"), r80Alt)

        // Lab 102 Base & Alt (PDF p.58)
        val lab102 = AtlasLabs.get(102)!!
        val r102Base = AtlasLabEngine.compute(lab102, lab102.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("تحقيق فرق", "فرق استلام", "مسودة محجوزة", "5,000", "لا قيد"), r102Base)
        val r102Alt = AtlasLabEngine.compute(lab102, lab102.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("مهمة مكتملة", "متطابقة", "جاهزة للترحيل", "5,000", "مدين وسيط ودائن مورد"), r102Alt)
        val r102FrAlt = AtlasLabEngine.compute(lab102, lab102.altValues, AppLanguage.FR).map { AtlasLabEngine.formatCell(it) }
        assertEquals("Prête à comptab.", r102FrAlt[2])

        // Lab 103 Base & Alt (PDF p.58)
        val lab103 = AtlasLabs.get(103)!!
        val r103Base = AtlasLabEngine.compute(lab103, lab103.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("2", "1", "105", "0", "8"), r103Base)
        val r103Alt = AtlasLabEngine.compute(lab103, lab103.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("0", "2", "140", "0", "8"), r103Alt)

        // Lab 104 Base & Alt (PDF p.59)
        val lab104 = AtlasLabs.get(104)!!
        val r104Base = AtlasLabEngine.compute(lab104, lab104.baseValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("-15", "17.6471", "850,000", "40"), r104Base)
        val r104Alt = AtlasLabEngine.compute(lab104, lab104.altValues).map { AtlasLabEngine.formatCell(it) }
        assertEquals(listOf("-50", "100", "500,000", "40"), r104Alt)
    }

    @Test
    fun parseNumberHandlesThousandsDecimalAndArabicDigits() {
        assertEquals(1000.0, AtlasLabEngine.parseNumber("1,000")!!, 1e-9)
        assertEquals(6300.5, AtlasLabEngine.parseNumber("6,300.50")!!, 1e-9)
        assertEquals(1.5, AtlasLabEngine.parseNumber("1,5")!!, 1e-9)
        assertEquals(1000.5, AtlasLabEngine.parseNumber("١٬٠٠٠٫٥")!!, 1e-9)
    }

    @Test
    fun lab103HandlesFloatBoundaryEpsilon() {
        val lab103 = AtlasLabs.get(103)!!
        // 0.3 * 1 + 0.3 * 2 = 0.8999999999999999 vs 0.9 exact boundary
        val res = AtlasLabEngine.compute(lab103, listOf(0.9, 1.0, 2.0, 0.3, 0.3, 10.0, 20.0))
        assertEquals("1", AtlasLabEngine.formatCell(res[0]))
        assertEquals("2", AtlasLabEngine.formatCell(res[1]))
    }

    @Test
    fun trilingualSearchIndexAndNormalizationWork() {
        assertEquals("احسب", AtlasQuestions.normalizeArabicSearch("أحسب"))
        assertEquals("42", AtlasQuestions.normalizeArabicSearch("٤٢"))
        assertEquals("104", AtlasQuestions.normalizeArabicSearch("١٠٤"))
        assertEquals("impot", AtlasQuestions.normalizeArabicSearch("Impôt"))
        assertEquals("cout rendu", AtlasQuestions.normalizeArabicSearch("Coût rendu"))
        assertEquals("equilibre", AtlasQuestions.normalizeArabicSearch("Équilibre"))

        val taxQuery = AtlasQuestions.normalizeArabicSearch("ضريبة")
        assertTrue(AtlasQuestions.matchesSearch(1, taxQuery))

        val landedQuery = AtlasQuestions.normalizeArabicSearch("landed cost")
        assertTrue(AtlasQuestions.matchesSearch(3, landedQuery))

        val frTaxQuery = AtlasQuestions.normalizeArabicSearch("impot")
        assertTrue(AtlasQuestions.matchesSearch(1, frTaxQuery))

        val frCoutQuery = AtlasQuestions.normalizeArabicSearch("cout")
        assertTrue(AtlasQuestions.matchesSearch(3, frCoutQuery))

        val ifrs18Query = AtlasQuestions.normalizeArabicSearch("ifrs 18")
        assertTrue(AtlasQuestions.all.any { AtlasQuestions.matchesSearch(it.id, ifrs18Query) } ||
            AtlasReferences.all.values.any { AtlasQuestions.normalizeArabicSearch(it.label).contains(ifrs18Query) })
    }

    @Test
    fun frenchDomainTerminologyHasNoKnownErrors() {
        val allFrQuestionText = (1..104).joinToString(" ") { id ->
            val q = AtlasQuestions.get(id)!!
            AtlasQuestions.titleFor(q, AppLanguage.FR) + " " + AtlasQuestions.paragraphsFor(q, AppLanguage.FR).joinToString(" ")
        }
        val forbiddenTerms = listOf("JVBRG", "TAEG", "Jour paie", "gain manqué", "enchère d’appel", "tableau de bord équilibré")
        forbiddenTerms.forEach { bad ->
            assertTrue("Forbidden term '$bad' found in FR questions", !allFrQuestionText.contains(bad))
        }
        val allFrLabText = AtlasLabsFr.byId.values.joinToString(" ") {
            it.title + " " + it.description + " " + it.fields.joinToString(" ") + " " + it.headers.joinToString(" ")
        }
        forbiddenTerms.forEach { bad ->
            assertTrue("Forbidden term '$bad' found in FR labs", !allFrLabText.contains(bad))
        }
        assertTrue(allFrQuestionText.contains("JVAERG"))
        assertTrue(allFrLabText.contains("TEA %"))
    }
}
