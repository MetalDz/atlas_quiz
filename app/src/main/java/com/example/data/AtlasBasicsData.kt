package com.example.data

object AtlasBasicsData {
    val startGuideNotes: List<String> = listOf(
        "أطلس | الجزء الثالث | 26 ديسمبر 2026 — يعمل التطبيق محليًا بالكامل دون حساب أو خادم.",
        "ابدأ بتجربة المسار الموصى به للحصة الأولى: السؤال 42 ثم 68 ثم 80.",
        "اقرأ الفرضية قبل الضغط على «احسب»، ودوّن التفسير ثم اضغط «جرّب البديل» لمقارنة العمودين.",
        "في 102 اختر أيًا من مناظير الأنظمة الثلاثة (SAP Fiori / Dynamics 365 / Odoo). في 103 اختر مسألة من المجالات الأربعة.",
        "مشاركة / حفظ CSV تسجّل بيانات التمرين الحالي بصيغة متوافقة مع Excel. عند تبديل السؤال تعود المدخلات إلى الأساس.",
        "كل القيم التعليمية افتراضية ما لم يُذكر المصدر والتاريخ. لا تُدخل معلومات شخصية. المراجع الخارجية اختيارية وتحتاج اتصالًا عند فتحها."
    )

    val practiceNotes: List<String> = listOf(
        "أخطر خطأ مهني هو قبول الرقم قبل فحص مصدره. ابدأ كل عرض بمستند، واعزل من يوافق عمّن يسجل.",
        "احتفظ بالتاريخ والنسخة وسجل أسباب الاستبعاد. افحص حالة فشل واحدة على الأقل بدل الاكتفاء بإعادة الأرقام النموذجية.",
        "تطور يستحق الاستعداد له هو معيار IFRS 18، النافذ للفترات السنوية التي تبدأ في 1 يناير 2027 أو بعده مع السماح بالتطبيق المبكر: راجع تصنيفات بيان الربح أو الخسارة والمجاميع الفرعية والمقاييس المحددة من الإدارة.",
        "للتدريب الميداني: اطلب من فريق إعداد الفاتورة ومن آخر مراجعة الاستلام والاعتماد في 102، وقارن في Hujja نتائج نسختين من القاعدة على بيانات واحدة."
    )

    val consolidationChecklist: List<String> = listOf(
        "1. طابق الفاتورة 120 بين الدفترين. بافتراض سداد 70، يفسر الباقي 50 رصيدي الطرفين. ألغِ بالمدين المورد والدائن العميل.",
        "2. ألغِ بالمدين المبيعات والدائن تكلفة المبيعات 120. الأثر الصافي على مجمل الربح صفر حتى هذه النقطة.",
        "3. أعد تقييم الجزء الباقي في المخزون إلى التكلفة الأصلية عبر مدين تكلفة المبيعات ودائن المخزون بقيمة الربح غير المحقق.",
        "4. إن بيع الباقي لطرف خارجي في الفترة التالية، تابع تحرير الربح المؤجل في ورقة التوحيد ولا تكرر الاستبعاد آليًا."
    )

    val basicsHtmlSource: String = """<!doctype html><html lang="ar" dir="rtl"><meta charset="utf-8"><title>سطر فاتورة</title>
<style>body{font:20px/2 Tahoma;margin:8% auto;max-width:620px;padding:20px;background:#eef6f4;color:#143951}input,button{font:inherit;max-width:90%}output{display:block;color:#075d51}</style>
<h1>سطر فاتورة • 59 و63</h1>
<p>ثمن القطعة 19.90. جرّب ثلاث قطع، ثم عدّل الكمية. افتح المصدر في محرّر نصوص لدراسة الربط.</p>
<form id="bill"><label for="qty">عدد القطع </label><input id="qty" type="number" min="1" max="100000" step="1" value="3" required>
<button>احسب</button><output id="net"></output></form>
<script>
const qty=document.getElementById('qty'),net=document.getElementById('net')
qty.oninput=()=>net.textContent=''
document.getElementById('bill').onsubmit=e=>{
 e.preventDefault()
 const q=qty.valueAsNumber
 if(Number.isInteger(q)&&q>0) net.textContent='الإجمالي '+(q*1990/100).toFixed(2)
}
</script></html>"""

    val basicsPythonSource: String = """\"\"\"Python 3 • Run with python basics.py. No external modules or files.\"\"\"
from decimal import Decimal as D, ROUND_HALF_UP
import sqlite3
db = sqlite3.connect(':memory:')
db.execute('PRAGMA foreign_keys=ON')
db.executescript(\"\"\"
CREATE TABLE docs(id TEXT PRIMARY KEY);
CREATE TABLE lines(doc TEXT NOT NULL REFERENCES docs(id),seq INTEGER,
 account TEXT,dr INTEGER NOT NULL,cr INTEGER NOT NULL,
 CHECK((dr>0 AND cr=0) OR (cr>0 AND dr=0)),PRIMARY KEY(doc,seq));
\"\"\")
amount = (D('3')*D('19.90')).quantize(D('.01'), rounding=ROUND_HALF_UP)
cents = int(amount*100)
def post(ref,credit):
    with db:
        db.execute('INSERT INTO docs VALUES(?)',(ref,))
        db.executemany('INSERT INTO lines VALUES(?,?,?,?,?)',
                       [(ref,1,'AR',cents,0),(ref,2,'Sales',0,credit)])
        if db.execute('SELECT doc,SUM(dr-cr) FROM lines GROUP BY doc HAVING SUM(dr-cr)<>0').fetchall():
            raise ValueError('Unbalanced journal')
post('J1',cents)
try:
    post('J2',cents-1)
except ValueError:
    print('J2 rejected and rolled back')
print('J1 =',amount, db.execute('SELECT * FROM lines').fetchall())
assert db.execute('SELECT COUNT(*) FROM docs').fetchone()[0] == 1"""
}
