package com.example.data

internal val atlasQuestionsEn59To104: Map<Int, QuestionTranslation> = mapOf(
    59 to QuestionTranslation(
        title = "What Do We Need from HTML?",
        paragraphs = listOf(
            "Build the page with a heading, form, clearly labeled inputs, submit button, and output element. Set document language and direction explicitly while keeping numeric inputs independently LTR. HTML structures content, CSS styles it, and JavaScript runs the calculation.",
            "<label for=\"qty\">Quantity</label> <input id=\"qty\" type=\"number\" min=\"0\" step=\"1\" required> <output id=\"net\"></output>",
            "Try clearing the quantity or entering a negative number. Always validate fields on submit instead of relying on appearance alone. Open basics.html in Tools to test live updates."
        )
    ),
    60 to QuestionTranslation(
        title = "What Do We Need from Python?",
        paragraphs = listOf(
            "Learn core types, lists, dicts, loops, functions, CSV reading, error handling, and assertions. Construct Decimal values from strings for money and declare rounding rules explicitly rather than leaving rounding to display formatting.",
            "from decimal import Decimal as D ; total = D('3') * D('19.90') ; assert total == D('59.70')",
            "Run basics.py locally with Python 3 to post a balanced entry and validate the SQL check. Break one side in a test copy to watch rollback trigger. The built-in simulator requires no Python installation."
        )
    ),
    61 to QuestionTranslation(
        title = "How Do We Design an Accounting Database?",
        paragraphs = listOf(
            "Define entities and relationships: one invoice header to many lines; one journal header to many postings. Primary keys uniquely identify rows while foreign keys protect integrity. Store money using exact decimals or integer minor units (cents).",
            "Journal J1 contains a debit AR line of 5970 cents and a credit Sales line of 5970 cents. Place a uniqueness constraint on (doc, seq) and verify group balance before committing the transaction.",
            "Enable PRAGMA foreign_keys=ON in SQLite. Separate backups from exports and test restoration. A single-line check constraint cannot prove the full document balances."
        )
    ),
    62 to QuestionTranslation(
        title = "What SQL Queries Are Essential?",
        paragraphs = listOf(
            "Use SELECT to project fields, WHERE to filter before aggregation, JOIN to relate tables, GROUP BY to aggregate, and HAVING to filter group totals. Watch for row multiplication when joining invoice lines to multiple payments.",
            "SELECT doc, SUM(dr-cr) AS gap FROM lines GROUP BY doc HAVING SUM(dr-cr) <> 0;",
            "On clean data, this query returns zero rows—though zero rows do not prove no document was omitted entirely. Also reconcile header counts against the source system and always bind user inputs as parameters."
        )
    ),
    63 to QuestionTranslation(
        title = "JavaScript Basics for the Lab",
        paragraphs = listOf(
            "Read numeric input values, check finiteness, sign, and percentage bounds. Keep calculation functions separate from DOM updates, render output safely as plain text, and isolate input defaults from results.",
            "const q = document.getElementById('qty').valueAsNumber; if (Number.isFinite(q)) document.getElementById('net').textContent = (q * 1990 / 100).toFixed(2);",
            "The full training script rejects blanks and fractional unit counts. Test qty = 3 at 19.90 and compare 59.70 against Python output. Two-decimal formatting alone does not fix floating-point errors."
        )
    ),
    64 to QuestionTranslation(
        title = "Current & Deferred Income Tax",
        paragraphs = listOf("Adjust profit by additions and deductions. Compute current tax only on a positive taxable base. Measure deferred tax liability on the positive asset difference using an equal reversal rate. Excludes loss carryforwards and deferred tax assets.")
    ),
    65 to QuestionTranslation(
        title = "Public-Sector Budget Execution",
        paragraphs = listOf("Verify monotonically decreasing stages from appropriation down to payment. Subtract commitment from appropriation, and paid amount from verified service. Distinguish cash outlay from accrued obligation.")
    ),
    66 to QuestionTranslation(
        title = "Allocating Freight & Insurance",
        paragraphs = listOf("Allocate freight by weight and insurance by value. Load each item's share into its landed cost. Confirm allocation residual equals zero before posting.")
    ),
    67 to QuestionTranslation(
        title = "Inventory Card & Physical Count",
        paragraphs = listOf("Compute weighted average cost of units available before issue. Compare physical count to book balance, then test NRV write-down on counted units. Surpluses also require investigation.")
    ),
    68 to QuestionTranslation(
        title = "Preparing an Invoice & Receivable",
        paragraphs = listOf("Compute net base after discount, then apply tax. Check supplier/customer reference uniqueness. Block approval on duplicates even when arithmetic passes; blocked figures are preview only.")
    ),
    69 to QuestionTranslation(
        title = "Simplified Expected Credit Loss (ECL)",
        paragraphs = listOf("Multiply exposure × PD × LGD as a static single-period check. Subtract existing allowance to find build or release. Does not model full discounted IFRS 9 multi-scenario curves.")
    ),
    70 to QuestionTranslation(
        title = "Selecting an Import Quote",
        paragraphs = listOf("Normalize currency and delivery basis first. Add freight and insurance only to Quote A. Compare landed unit cost before evaluating lead time, quality, and risks.")
    ),
    71 to QuestionTranslation(
        title = "Foreign Payable Closing & Settlement",
        paragraphs = listOf("Multiply the foreign invoice by each local FX rate. Losses are positive and gains negative in the FX columns. Keep historical inventory cost separate from payable retranslation.")
    ),
    72 to QuestionTranslation(
        title = "Incremental Project Cash Flows",
        paragraphs = listOf("Sum initial investment outlay. Deduct tax on positive operating profit from annual cash savings. Add net salvage value and working capital release once in the final year.")
    ),
    73 to QuestionTranslation(
        title = "NPV, IRR & Payback Period",
        paragraphs = listOf("Discount two positive cash flows and subtract initial outlay. Solve the quadratic root for IRR. Simple payback assumes even cash arrival within the recovery year.")
    ),
    74 to QuestionTranslation(
        title = "Lease Liability & CIF Quote",
        paragraphs = listOf("Compute the present value of ordinary lease payments and split Year 1 interest vs. principal reduction. Separately, sum goods price, freight, and insurance once for a CIF quote.")
    ),
    75 to QuestionTranslation(
        title = "Transfer Pricing & Balanced Scorecard",
        paragraphs = listOf("Compute both division profits and verify group total cancels the internal transfer. Weight scorecard pillars 40% / 30% / 20% / 10%. Do not infer tax authority acceptance.")
    ),
    76 to QuestionTranslation(
        title = "Estimating Lost Margin Damages",
        paragraphs = listOf("Subtract recovered orders, then multiply remaining units by positive unit margin. Add documented, reasonable mitigation costs. Single-period calculation without discounting.")
    ),
    77 to QuestionTranslation(
        title = "Cut-Off & Revenue Recognition Test",
        paragraphs = listOf("Assume one performance obligation with all-or-nothing delivery. Before control transfers, record prepayment as a contract liability and test inventory NRV. On delivery, recognize revenue and COGS.")
    ),
    78 to QuestionTranslation(
        title = "Balance Sheet & Responsibility Centers",
        paragraphs = listOf("Derive equity from Assets minus Liabilities, then allocate shared maintenance by service hours. Compare branch contribution before and after allocation.")
    ),
    79 to QuestionTranslation(
        title = "Fair Value via Income Approach",
        paragraphs = listOf("Use market-participant cash flows and a matching discount rate. Sum both present values. Income approach applies when appropriate and never overrides an identical Level 1 quote.")
    ),
    80 to QuestionTranslation(
        title = "Profit-to-Cash Bridge",
        paragraphs = listOf("Add depreciation and payables change; subtract inventory and receivables changes. Add investing and financing cash flows with their signs. Assumes no other adjustments.")
    ),
    81 to QuestionTranslation(
        title = "Break-Even Sensitivity Scenario",
        paragraphs = listOf("Compute unit contribution margin and round break-even units up. Cap actual sales at the lesser of demand and capacity. Check whether the plant can reach break-even.")
    ),
    82 to QuestionTranslation(
        title = "Normalizing a Benchmark Comparison",
        paragraphs = listOf("Exclude services not offered by the peer benchmark. Divide adjusted cost by order count, then measure the gap as a percentage of the benchmark.")
    ),
    83 to QuestionTranslation(
        title = "Bond, Equity Return & Debt Service",
        paragraphs = listOf("Sum present values of coupons and principal redemption. Measure total equity return including dividends. Separately, compute debt service assuming coupon equals interest plus maturing principal.")
    ),
    84 to QuestionTranslation(
        title = "Testing Price & Volume Signals",
        paragraphs = listOf("Classify where the close lands relative to support/resistance. In this drill only, an upside breakout is confirmed when price exceeds the average and relative volume ≥ 1.2. Not a trading recommendation.")
    ),
    85 to QuestionTranslation(
        title = "Loss Tranche Waterfall Structuring",
        paragraphs = listOf("Allocate portfolio loss sequentially from first-loss upward. Estimate mezzanine protection cost using a two-state undiscounted expected loss plus hedge fee.")
    ),
    86 to QuestionTranslation(
        title = "Cloud Cost & Crowdfunding Campaign",
        paragraphs = listOf("Calculate Year 1 SaaS cost including initial migration. In a separate all-or-nothing campaign, pledges collect only if the target is met and refund otherwise.")
    ),
    87 to QuestionTranslation(
        title = "Mutual Fund NAV vs. ETF Price",
        paragraphs = listOf("Divide net assets by shares to obtain NAV. Compare ETF price to NAV and apply fixed trading commission. Assumes flat NAV and zero mutual fund fee for contrast.")
    ),
    88 to QuestionTranslation(
        title = "Parallel Prudential & Shariah Review",
        paragraphs = listOf("Compare a simplified capital ratio against an internal floor while checking documentary Shariah approval separately. Does not represent full IFSB or AAOIFI verification.")
    ),
    89 to QuestionTranslation(
        title = "Shock to a Leveraged Margin Position",
        paragraphs = listOf("Hold debt constant and drop asset value. Compute new equity, return on equity, actual equity ratio, and maintenance cash shortfall (excluding fees).")
    ),
    90 to QuestionTranslation(
        title = "CFD Profit & Loss Impact",
        paragraphs = listOf("Multiply price difference by equivalent units, reversing sign for short positions before costs. Ignores intraday stop-out triggers in this simplified drill.")
    ),
    91 to QuestionTranslation(
        title = "Three-Day Moving Average Window",
        paragraphs = listOf("Start with the average of Days 1–3. Drop Day 1 for the new SMA; for EMA, blend 50% new close with 50% prior average.")
    ),
    92 to QuestionTranslation(
        title = "RSI with Wilder Smoothing",
        paragraphs = listOf("Uses five initial changes then a sixth update for clarity. Separate absolute gains/losses divided by 5, then update via (4 × prev + change) ÷ 5.")
    ),
    93 to QuestionTranslation(
        title = "Three-Company Stock Screener",
        paragraphs = listOf("Require both minimum market cap and margin. Flag missing data on Company C before accepting. Screening does not rank quality or issue buy signals.")
    ),
    94 to QuestionTranslation(
        title = "Partial Sale Settlement",
        paragraphs = listOf("Multiply sold quantity by price minus commission. Reduce shares on execution and move receivable into cash only once settlement is confirmed.")
    ),
    95 to QuestionTranslation(
        title = "Market Cap & Trading Activity",
        paragraphs = listOf("Multiply close price by shares outstanding. Sum separate trade values, add rest-of-market cap, and divide by total company count.")
    ),
    96 to QuestionTranslation(
        title = "Free Cash Flow & ROIC",
        paragraphs = listOf("Subtract CapEx from operating cash flow. Divide after-tax operating profit (NOPAT) by average invested capital. Taxes apply only when operating profit is positive.")
    ),
    97 to QuestionTranslation(
        title = "Sales Segment Profitability",
        paragraphs = listOf("Model one product, customer, and channel. Separate direct costs from allocated overhead, then reconcile the result to the matching GL balance.")
    ),
    98 to QuestionTranslation(
        title = "Which Average Serves the Decision?",
        paragraphs = listOf("Compare the unweighted price mean with the unit-weighted average. Observe how both converge when weights are equal.")
    ),
    99 to QuestionTranslation(
        title = "Compounding, Discounting & Annuities",
        paragraphs = listOf("Divide nominal rate by compounding periods per year and multiply years by frequency. Separate lump-sum compounding from annuity PV. Test zero interest.")
    ),
    100 to QuestionTranslation(
        title = "Quote vs. Model vs. Carrying Value",
        paragraphs = listOf("Assume access to the principal market. Check quote eligibility before comparing against a model. Do not auto-adopt model output if a condition fails.")
    ),
    101 to QuestionTranslation(
        title = "Spot vs. Forward Contract",
        paragraphs = listOf("Compare an importer's locked forward cost to buying spot at maturity. Today's spot serves as reference only without carry cost.")
    ),
    102 to QuestionTranslation(
        title = "Three ERP Views for One Invoice",
        paragraphs = listOf("Compare PO, Receipt, and Price under a strict final-invoice policy. Inspect role task (Fiori), three-way match (Dynamics), and draft journal (Odoo). Educational local rules.")
    ),
    103 to QuestionTranslation(
        title = "Constrained Resource Optimization",
        paragraphs = listOf("Enumerate all integer combinations of two products respecting hours and demand caps. Maximize total contribution; ties return the first solution.")
    ),
    104 to QuestionTranslation(
        title = "Reading a Virtual Asset Shock",
        paragraphs = listOf("Pure awareness exercise with no buying, selling, or portfolio advice. Calculate index drawdown, rebound needed, theoretical value, and remaining liquidity.")
    )
)
