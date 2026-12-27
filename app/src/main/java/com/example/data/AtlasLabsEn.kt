package com.example.data

import com.example.model.AppLanguage
import com.example.model.LabDefinition
import com.example.model.LabPerspectivePreset

internal data class LabTextTranslation(
    val title: String,
    val fields: List<String>,
    val description: String,
    val headers: List<String>
)

object AtlasLabsEn {
    private fun t(
        title: String,
        fields: String,
        description: String,
        headers: String
    ) = LabTextTranslation(
        title = title,
        fields = fields.split('|'),
        description = description,
        headers = headers.split('|')
    )

    internal val byId: Map<Int, LabTextTranslation> = mapOf(
        42 to t("Sales Order Release", "Stock|Confirmed inbound|Reserved|Order qty|Price|Discount %|Open exposure|Credit limit", "Subtract reserved stock from on-hand plus inbound, then compute net order after discount. Hold the order if either credit or stock fails.", "Available|Net order|Credit excess|Decision"),
        44 to t("Hujja • Two Hypothetical Policies", "Debt|Market cap|Assets|Limit A %|Limit B %|Permissible biz (1/0)|Source available (1/0)", "Divide debt by market cap (Policy A) and total assets (Policy B). Check evidence and activity before comparing ratios. Educational rules only.", "A %|B %|Policy A|Policy B"),
        56 to t("Reconciliation, Fee & Group Ledger", "Invoice|Payment day|Discount term|Net term|Discount %|Fee %|Bank receipt|Group adj ±", "Apply cash discount up to discount term, then deduct fee on net receipt. Subtract expected cash from bank statement and adjust group ledger separately.", "Discount|Fee|Expected bank|Bank diff|Days late|Group view"),
        64 to t("Current & Deferred Tax", "Pre-tax profit ±|Add-backs|Deductions|Rate %|Asset carrying val|Tax base", "Adjust profit for add-backs and deductions. Apply current tax only to positive base. Measure deferred liability on positive temporary gap.", "Taxable base|Current tax|Temp diff|Deferred liab|Review"),
        65 to t("Public Budget Execution", "Appropriation|Commitment|Verified service|Payment order|Paid", "Check decreasing stages from appropriation down to payment. Subtract commitment from appropriation and paid from verified service.", "Uncommitted|Unliquidated|Verified unpaid|Ordered unpaid|Cash exec %"),
        66 to t("Freight & Insurance Allocation", "Weight A|Weight B|Value A|Value B|Freight|Insurance", "Allocate freight by weight and insurance by value. Load each item's share into landed cost and verify residual equals zero.", "Freight A|Ins A|Cost A|Cost B|Residual"),
        67 to t("Inventory Card & Physical Count", "Opening qty|Opening unit cost|Received qty|Received unit cost|Issued qty|Physical count|NRV per unit", "Compute weighted average cost before issue. Compare physical count to book balance, then test NRV write-down on counted units.", "Avg cost|Book qty|Count diff ±|Count val diff|Write-down|Post-test val"),
        68 to t("Invoice Preparation & AR", "Units|Price|Discount %|Tax %|Payment|Duplicate ref (1/0)", "Compute net base after discount, then tax. Check duplicate ref; block approval if duplicated even when math is valid.", "Net base|Tax|Total|Customer bal|Status"),
        69 to t("Simplified Expected Credit Loss", "EAD|PD %|LGD %|Existing allowance|Annual yield %", "Multiply exposure × PD × LGD for a static one-period check. Subtract existing allowance to compute build or release.", "ECL|Adj ±|Net loan|Gross yield"),
        70 to t("Selecting an Import Quote", "Quote A|Freight A|Ins A|Quote B all-in|Shared fees|Units", "Align currency and delivery terms first. Add freight and insurance only to A, then compare unit cost before non-price factors.", "Unit A|Unit B|Total A−B|Cheapest"),
        71 to t("Foreign Payable Closing & Settlement", "FX invoice|Initial rate|Closing rate|Payment rate", "Multiply foreign amount by each local rate. Positive variance = loss; negative = gain. Keep historical inventory cost separate.", "Initial entry|Closing liab|Closing FX ±|Post-close ±|Local paid|Total FX ±"),
        72 to t("Incremental Project Cash Flows", "Machine|Install|Working cap|Annual saving|Depreciation|Tax %|Net salvage", "Sum upfront outlay. Deduct tax on positive operating profit from cash savings. Add net salvage and working cap release in final year.", "Initial CF|Oper profit|Annual CF|Final yr CF"),
        73 to t("NPV, IRR & Payback", "Initial outlay|Year 1 CF|Year 2 CF|Discount %", "Discount both cash flows and subtract outlay. Solve quadratic root for IRR. Simple payback assumes uniform intra-year cash arrival.", "NPV|IRR %|Payback yrs|Verdict"),
        74 to t("Lease Liability & CIF Quote", "Annual payment|Years|Discount %|Goods price|Freight|Insurance", "Compute PV of end-of-year payments and split Year 1 interest vs. principal. Separately sum price + freight + insurance for CIF.", "Initial liab|Yr 1 interest|Principal paid|Ending bal|CIF quote"),
        75 to t("Transfer Pricing & Scorecard", "Product cost|Transfer price|External sale|Finishing cost|Finance %|Customer %|Process %|Learning %", "Compute both unit profits and check consolidated sum cancels transfer. Weight scorecard pillars 40/30/20/10%.", "Prod unit|Sales unit|Group total|Scorecard %"),
        76 to t("Lost Margin Damages Estimate", "Lost orders|Recovered orders|Unit price|Avoidable cost|Mitigation cost", "Subtract recovered orders, multiply remaining units by positive margin, and add documented mitigation expenses.", "Net units|Unit margin|Lost margin|Init estimate"),
        77 to t("Cut-Off & Accrual Test", "Contract value|Prepayment|Inv cost|Est selling price|Cost to sell|Control passed (1/0)", "Single performance obligation, all-or-nothing delivery. Before transfer, keep prepayment as liability and test inventory NRV.", "Revenue|Contract liab|Receivable|End inv|Period exp"),
        78 to t("Balance Sheet & Profit Center", "Assets|Liabilities|Shared maint|Branch share %|Branch sales|Direct cost", "Compute equity from Assets − Liabilities, allocate shared maintenance by hours, and compare branch result pre/post allocation.", "Equity|Branch alloc|Other centers|Contrib.|Branch net"),
        79 to t("Fair Value (Income Approach)", "Year 1 CF|Year 2 CF incl exit|Market rate %", "Discount market-participant cash flows at matching rate and sum both PVs. Never overrides identical active Level 1 quotes.", "PV Yr 1|PV Yr 2|Estimate"),
        80 to t("Profit-to-Cash Bridge", "Profit ±|Depreciation|Inv change ±|AR change ±|AP change ±|Investing ±|Financing ±|Opening cash", "Add depreciation and AP change; subtract inventory and AR changes. Add investing and financing flows with signs.", "WC increase|Operating CF|Cash change|Ending cash"),
        81 to t("Break-Even Sensitivity", "Price|Unit var cost|Fixed cost|Capacity|Demand", "Compute unit contribution margin and round break-even up. Cap sales at min(demand, capacity) and test profitability.", "Margin|Break-even|Sales units|Profit|Status"),
        82 to t("Benchmark Normalization", "Total cost|Out-of-scope cost|Order count|Benchmark/order", "Strip costs not provided by peer benchmark. Divide adjusted cost by orders and measure percentage gap vs. benchmark.", "Cost/order|Unit gap|Gap %|Total gap"),
        83 to t("Bond, Equity & Debt Service", "Par value|Coupon %|Years|Yield %|Stock buy|Stock exit|Dividend|Cash for debt|Maturing principal", "Sum PV of coupons and par. Measure total equity return including dividend. Separately test debt service coverage.", "Bond price|Equity ret %|Debt service|Coverage x"),
        84 to t("Price & Volume Signal Test", "Prior support|Prior resist|Close|Volume|Avg volume|Prior MA", "Classify close position. In this drill, breakout confirms only if close > MA and relative volume >= 1.2.", "Position|Rel vol|Close−MA|Condition"),
        85 to t("Loss Tranche Structuring", "Pool|First loss|Mezzanine|Assumed loss|Scenario prob %|Hedge fee", "Allocate loss sequentially across tranches. Price mezzanine cover using undiscounted two-state expected loss plus fee.", "First loss|Mezzanine|Senior|Check diff|Illustr. price"),
        86 to t("Cloud Cost & Crowdfunding", "Users|Monthly fee|Migration cost|Goal|Pledges|Platform fee %", "Compute Year 1 cloud cost. For all-or-nothing campaign, net pledges collect only if goal is reached.", "Annual fee|Yr 1 total|Goal %|Net campaign"),
        87 to t("Mutual Fund NAV vs. ETF Price", "Assets|Liabilities|Units|ETF price|Trade units|Fixed comm", "Divide net assets by units for NAV. Compare ETF price vs. NAV and apply commission on trade.", "NAV|Prem/Disc %|Fund cost|ETF cost"),
        88 to t("Parallel Prudential & Shariah File", "Capital|RWA|Internal min %|Doc signed (1/0)|Board approved (1/0)|Reg evidence (1/0)", "Check simplified capital ratio vs. internal minimum separately from Shariah documents and approvals.", "Ratio %|Prudential|Shariah|Action"),
        89 to t("Leveraged Margin Shock", "Initial value|Debt|Drop %|Maint %", "Hold debt constant and lower asset value. Compute equity, ROE, actual ratio, and maintenance cash shortfall.", "Init lev|New equity|ROE %|Maint ratio %|Shortfall"),
        90 to t("CFD P&L Impact", "Open|Close|Contracts|Multiplier|Costs|Margin|Long (1/0)", "Multiply price diff by equivalent units; invert sign for shorts before deducting costs.", "Notional|Gross P&L|Net P&L|Margin ret %"),
        91 to t("3-Day Moving Average Window", "Day 1|Day 2|Day 3|Day 4", "Seed with Days 1–3 average. Drop Day 1 for SMA; use 50/50 blend of Day 4 and seed for EMA.", "Seed|SMA|EMA|Close−SMA"),
        92 to t("Wilder RSI Smoothing", "Close 1|Close 2|Close 3|Close 4|Close 5|Close 6|Close 7", "Five initial changes then sixth update. Average gains/losses ÷ 5, then update via (4 × prev + diff) ÷ 5.", "Init gain|Init loss|Init RSI|Updated RSI"),
        93 to t("Three-Company Screener", "Min cap|Min margin %|Cap A|Margin A %|Cap B|Margin B %|Cap C|Margin C %|C complete (1/0)", "Enforce both cap and margin rules. Flag incomplete Company C data before accepting.", "A|B|C"),
        94 to t("Partial Sale Settlement", "Shares held|Sold|Sell price|Unit cost|Commission|Prior cash|Settled (1/0)", "Compute net proceeds. Reduce shares on trade date and move receivable to cash only when settled.", "Shares left|Realized gain|Receivable|Cash avail"),
        95 to t("Market Cap & Turnover", "Shares out|Close|Qty 1|Price 1|Qty 2|Price 2|Rest market cap|Rest count", "Multiply close × shares outstanding. Sum trade values, add rest of market, and divide by total issuer count.", "Market cap|Volume|Turnover|VWAP|Total cap|Avg cap"),
        96 to t("Free Cash Flow & ROIC", "Operating CF ±|CapEx|EBIT ±|Tax %|Begin cap|End cap|WACC %", "Subtract CapEx from operating CF. Divide NOPAT by average invested capital (tax applies only on positive EBIT).", "FCF|NOPAT|Avg cap|ROIC %|Spread pts"),
        97 to t("Sales Segment Profitability", "Revenue|Discounts|COGS|Direct freight|Allocated OH|GL result ±", "Isolate direct margin from allocated overhead and reconcile segment result against GL balance.", "Net sales|Contribution|Allocated net|GL variance"),
        98 to t("Simple vs. Weighted Average", "Price A|Weight A|Price B|Weight B", "Compute unweighted mean vs. unit-weighted mean. Notice convergence when weights match.", "Simple|Weighted|Total value"),
        99 to t("Compounding, Discounting & Annuities", "Principal|Nominal %|Periods/yr|Years|End payment", "Divide rate by compounding frequency and multiply years × freq. Test zero interest rate case.", "Future val|EAR %|Annuity PV|PV of lump"),
        100 to t("Quote vs. Model vs. Book Value", "Book val|Quoted price|Model est|Active mkt (1/0)|Identical (1/0)|Orderly (1/0)", "Verify active-market quote eligibility before preferring a model. Do not auto-adopt model output.", "Quote−Book|Model−Quote|Action"),
        101 to t("Spot vs. Forward Contract", "FX amount|Spot today|Forward rate|Spot at maturity", "Compare locked forward outlay against buying spot at maturity. Today's spot is reference only.", "Spot today|Locked cost|Future spot|Savings/Opp"),
        102 to t("Three ERP Views • One Invoice", "PO qty|Receipt qty|Invoice qty|PO price|Invoice price|Approved (1/0)", "Strict 3-way match policy: inspect Fiori role task, Dynamics variance match, and Odoo draft entry.", "Fiori task|Dynamics match|Odoo status|Invoice amt|Entry"),
        103 to t("Constrained Resource Optimization", "Hours avail|Demand cap A|Demand cap B|Hours A|Hours B|Margin A|Margin B", "Enumerate integer feasible pairs respecting hours and demand caps. Maximize total contribution.", "Units A|Units B|Best margin|Hours left|Feasible #"),
        104 to t("Virtual Asset Shock Exercise", "Ref index|Post-shock index|Hypo supply|Liquidity drop %", "Awareness drill only—no trading. Measure drawdown, rebound required, theoretical value, and remaining liquidity.", "Change %|Rebound %|Theo value|Liq left %")
    )

    val lab103PerspectivesEn: List<LabPerspectivePreset> = listOf(
        LabPerspectivePreset(
            label = "Accounting",
            note = "Allocate 8 audit hours across short and deep reviews. Margin represents risk points covered; mandatory reviews cannot be skipped.",
            values = listOf(8.0, 3.0, 5.0, 2.0, 4.0, 30.0, 45.0)
        ),
        LabPerspectivePreset(
            label = "Financial Eng.",
            note = "A 15M budget across two repeatable projects. Hours represent millions invested; margin represents NPV in constant units.",
            values = listOf(15.0, 2.0, 3.0, 6.0, 5.0, 9.0, 7.0)
        ),
        LabPerspectivePreset(
            label = "Portfolio",
            note = "Split 12 budget units across two sleeves. Demand cap acts as a concentration limit; contribution reflects risk-adjusted score, not guaranteed return.",
            values = listOf(12.0, 2.0, 4.0, 4.0, 3.0, 5.0, 3.0)
        ),
        LabPerspectivePreset(
            label = "Software",
            note = "Use 24 processing minutes across audit batches and reporting jobs. Margin denotes service points; verify remaining compute time.",
            values = listOf(24.0, 5.0, 8.0, 5.0, 3.0, 18.0, 10.0)
        )
    )

    private val outputTextEn: Map<String, String> = mapOf(
        // Lab 42
        "نقص مخزون" to "Stock shortage",
        "مراجعة الائتمان" to "Credit review",
        "تحرير دون قيد بيع" to "Release (no sale entry)",
        // Lab 44
        "معلّق لنقص المصدر" to "Held (missing source)",
        "نشاط مستبعد" to "Excluded activity",
        "عبر شرط النسبة" to "Passed ratio",
        "تجاوز الحد" to "Exceeded limit",
        // Lab 64
        "افحص شروط أصل مؤجل" to "Check DTA criteria",
        "افحص الاستثناءات قبل الإثبات" to "Check exceptions first",
        // Lab 68
        "لم يُرحّل" to "Not posted",
        "مكرر موقوف" to "Duplicate blocked",
        "مدين عميل ودائن إيراد وضريبة" to "Dr AR / Cr Rev & Tax",
        // Lab 70
        "تعادل" to "Tie",
        "أ" to "A",
        "ب" to "B",
        // Lab 73
        "يتجاوز سنتين" to "> 2 yrs",
        "قيمة مضافة" to "Value added",
        "قيمة سالبة" to "Negative NPV",
        // Lab 81
        "هامش غير موجب" to "Non-positive margin",
        "يغطي التكاليف" to "Covers costs",
        "عجز" to "Shortfall",
        // Lab 83
        "لا استحقاق" to "No due",
        // Lab 84
        "فوق المقاومة" to "Above resist",
        "دون الدعم" to "Below support",
        "داخل النطاق" to "In range",
        "تحقق وصفي" to "Confirmed",
        "غير مكتمل" to "Incomplete",
        // Lab 88
        "اجتاز الفحص الأولي" to "Passed screen",
        "استكمال رقابي" to "Reg. follow-up",
        "مستندات حاضرة" to "Docs complete",
        "نقص مستندي" to "Missing docs",
        "عرض على المختص" to "Send to board",
        "تعليق للمراجعة" to "Hold for review",
        // Lab 89
        "انعدام القيمة" to "Zero value",
        // Lab 92
        "ثبات بلا تغير" to "Flat (undef.)",
        // Lab 93
        "رسملة دون الحد" to "Low cap",
        "هامش دون الحد" to "Low margin",
        "مرشح" to "Candidate",
        "بيانات ناقصة" to "Missing data",
        // Lab 100
        "الأولوية للسعر المطابق" to "Use active quote",
        "حلّل الأدلة قبل القياس" to "Review evidence first",
        // Lab 102
        "تحقيق فرق" to "Investigate diff",
        "مهمة مكتملة" to "Task complete",
        "بانتظار اعتماد" to "Pending approval",
        "فرق استلام" to "Receipt diff",
        "فرق طلب" to "PO diff",
        "فرق سعر" to "Price diff",
        "متطابقة" to "Matched",
        "جاهزة للترحيل" to "Ready to post",
        "مسودة محجوزة" to "Draft on hold",
        "مدين وسيط ودائن مورد" to "Dr GR/IR / Cr AP",
        "لا قيد" to "No entry",
        // Lab 104
        "غير ممكن من الصفر" to "Undefined from 0"
    )

    fun translateOutput(text: String, language: AppLanguage): String =
        if (language == AppLanguage.EN) outputTextEn[text] ?: text else text

    fun localizeLab(lab: LabDefinition, language: AppLanguage): LabDefinition {
        if (language == AppLanguage.AR) return lab
        val tr = byId[lab.id] ?: return lab
        return lab.copy(
            title = tr.title,
            fields = tr.fields,
            description = tr.description,
            headers = tr.headers
        )
    }
}
