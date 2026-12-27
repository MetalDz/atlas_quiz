package com.example.data

internal data class QuestionTranslation(
    val title: String,
    val paragraphs: List<String>
)

internal val atlasQuestionsEn1To58: Map<Int, QuestionTranslation> = mapOf(
    1 to QuestionTranslation(
        title = "Tax & Governmental Accounting",
        paragraphs = listOf(
            "Tax accounting starts from accounting profit, adds back non-deductible expenses, subtracts exemptions, and separates permanent from temporary differences. Current tax covers the taxable base for the period, while deferred tax arises from differences between carrying amounts and tax bases subject to recognition rules and exceptions. Collected VAT for the treasury is separate from income tax.",
            "Profit of 100 plus permanently disallowed expenses of 10 yields a taxable base of 110. At a 20% training rate, current tax is 22. If a machine has a carrying amount of 80 and a tax base of 60, a deferred tax liability of 4 may arise at the same rate. Never include permanent differences in deferred tax.",
            "In public-sector entities, track appropriation, commitment, liquidation (verification), payment order, and cash payment on a comparable basis. From an appropriation of 500, commitment 300, service received 240, and paid 200, there remains 200 uncommitted, 40 accrued unpaid, and 60 unexecuted. In Algeria, refer to Law 23-07 and its implementing rules. Try Labs 64 and 65."
        )
    ),
    2 to QuestionTranslation(
        title = "Does Warehousing Have Specialized Accounting?",
        paragraphs = listOf(
            "Yes, usually within an inventory sub-ledger and cost accounting. The WMS tracks bin location, batch, status, and movement, while the financial ledger records ownership, cost, and impairment. Separate consigned goods, reserved stock, and damaged items from stock available for sale.",
            "Start with 80 units, receive 40, and issue 35: theoretical balance is 85. If the physical count shows 82, freeze movement during counting and verify transfers and units of measure before posting a 3-unit shortage. At a unit cost of 12, the impact is 36.",
            "For interchangeable units, apply FIFO or weighted average under IAS 2, and compare cost against net realizable value (NRV). Routine storage is expensed; storage required for a further production stage may be capitalized. See Lab 67."
        )
    ),
    3 to QuestionTranslation(
        title = "How Do We Account for Freight & Supply Chains?",
        paragraphs = listOf(
            "Start with the contract and timing of control transfer, then match purchase order, bill of lading, goods receipt, and carrier invoice. Landed cost includes everything necessary to bring inventory to its present location and condition, such as inbound freight and non-refundable duties. Separate recoverable taxes, abnormal waste, and post-sale distribution costs.",
            "Two items weigh 300 kg and 700 kg. Allocating 1,000 of freight by weight assigns 300 and 700. If item A represents 80% of shipment value, its share of 200 value-based insurance is 160. Using a single allocation driver distorts product margins.",
            "When direct freight is incurred before the invoice arrives, debit Inventory and credit Accrued Freight using a documented estimate. Upon billing, adjust the difference between remaining inventory and COGS. For freight forwarders, gross vs. net revenue depends on the principal-versus-agent assessment. Try Lab 66."
        )
    ),
    4 to QuestionTranslation(
        title = "How Does Bank Accounting Work?",
        paragraphs = listOf(
            "A customer deposit is a liability on the bank's balance sheet, and a loan granted is an asset. On a cash deposit of 10,000, the bank debits Cash and credits Customer Deposits. When granting a 6,000 loan credited to the customer's account, it debits Loans and credits Deposits. Transfers to another bank affect liquidity and settlement later.",
            "IFRS 9 distinguishes amortized cost, FVOCI, and FVTPL based on the business model and cash flow characteristics of debt instruments. The effective interest rate spreads yield and integral fees over life, while distinct service fees are recognized separately.",
            "Under the general ECL model, expected credit losses move from 12-month to lifetime upon a significant increase in credit risk. For credit-impaired assets, interest is typically computed on the net carrying amount. Loss allowance is an expense against a contra-asset account and does not replace liquidity or regulatory capital metrics. Apply Lab 69."
        )
    ),
    5 to QuestionTranslation(
        title = "What Are Expenses & Income (Charges et Produits)?",
        paragraphs = listOf(
            "Expenses reduce profit and income increases it outside owner transactions. Income covers both revenues and gains—not physical goods. Separate operating from financing items, and distinguish classification by nature (e.g., wages) from function (e.g., cost of sales).",
            "A credit sale of 1,000 costing 600 creates revenue of 1,000 and expense of 600 without cash collection. Collecting the receivable later only moves Bank and Customer. Repaying loan principal reduces the liability; accrued interest is an expense unless capitalization criteria are met.",
            "At period-end, ask what service was consumed and which period benefited. A 1,200 annual insurance policy starting October 1 charges 300 to the year ending December 31 and leaves 900 as prepaid. Never confuse an asset with an expense just because both were paid."
        )
    ),
    6 to QuestionTranslation(
        title = "How Do Accounting Rules Interact?",
        paragraphs = listOf(
            "Identify the unit of account, contract, and governing standard, then verify recognition criteria and control transfer timing. Next, pick the measurement basis, record the entry, and review presentation and disclosure. A balanced trial balance never catches premature revenue.",
            "Goods costing 80 sell for 100 and require 25 to complete the sale. NRV is 75, so recognize a write-down of 5 before the sale. If a customer prepays 30 before control transfers, it is a contract liability despite cash arriving.",
            "A legal dispute alone does not justify an arbitrary reserve. Check present obligation, probability of outflow, and reliable estimate under IAS 37, and assess contingent liability disclosures. Document judgments and evidence dates. See Lab 77."
        )
    ),
    7 to QuestionTranslation(
        title = "Building a Consolidation Worksheet Step by Step",
        paragraphs = listOf(
            "The accurate term for the working schedule is Consolidation Worksheet (whereas Chart of Accounts is the list of ledger accounts). Define control scope, align reporting period, policies, and currency, and map every local account to a group line item with columns for Parent, Subsidiary, Adjustments, Eliminations, and Consolidated.",
            "A wholly owned parent sells goods costing 90 to its subsidiary for 120; one third remains in the group. Eliminate 120 from both Sales and COGS, then add 10 to COGS and reduce Inventory by 10 to remove unrealized profit. If 50 remains unpaid, eliminate intercompany receivable and payable for 50.",
            "Numeric sales columns: Parent 500, Subsidiary 300, Elimination -120, Consolidated 680. With costs of 350 and 200, consolidated COGS is 440 and gross profit is 240. Eliminate investment against equity at acquisition, checking goodwill, non-controlling interests, and deferred tax where applicable."
        )
    ),
    8 to QuestionTranslation(
        title = "Invoice vs. Billing System: What Is the Difference?",
        paragraphs = listOf(
            "An invoice is a demand-for-payment document; a billing system connects numbering sequences, customers, contract terms, tax rules, due dates, approvals, ledger posting, and collections. Separate drafts from posted invoices and correct posted invoices via linked credit notes preserving the audit trail.",
            "Ten units priced at 100 with a 10% trade discount give a net base of 900. At a 20% training tax rate, the entry debits Receivable 1,080 and credits Revenue 900 and Tax Payable 180 once delivery and recognition criteria are met.",
            "Build a composite key of vendor + invoice number + year, and check near-duplicates by amount and date. Never assign a new internal number to hide a duplicate copy. Proposed fields are not an exhaustive statutory checklist. Try Lab 68."
        )
    ),
    9 to QuestionTranslation(
        title = "Financial Position, Cost Center & Profit Center",
        paragraphs = listOf(
            "Financial position is a snapshot of assets, liabilities, and equity on a specific date. A cost center tracks spending responsibility (e.g., maintenance). A profit center tracks both revenue and cost (e.g., a retail branch). An investment center extends accountability to capital employed.",
            "Assets of 900 and liabilities of 350 leave equity of 550. Plant maintenance of 60 allocated 40% to Branch A by service hours assigns 24. If Branch A sells 200 with direct cost 130, its result after allocation is 46.",
            "An entry may tag both an expense account and a cost center, from which the ERP derives the profit center—do not double-count the expense. Evaluate managers on controllable items and display allocations separately. Try Lab 78."
        )
    ),
    10 to QuestionTranslation(
        title = "What Does International Trade Cover?",
        paragraphs = listOf(
            "Cross-border exchange of goods or services links the sales contract to freight, insurance, customs, payment terms, and currency. Agree explicitly on specifications, quantity, delivery place, Incoterm rule and edition, payment timing, and dispute resolution.",
            "Supplier A quotes 10,000 ex-origin while Supplier B quotes 10,600 including freight and insurance. If add-ons for A cost 850, Supplier B is 250 cheaper on a comparable pre-duty basis assuming equal quality and lead time.",
            "Check trade restrictions, certificates of origin, and compliance before comparing quotes. Incoterms alone do not govern title transfer, payment terms, or damages. Try Lab 70."
        )
    ),
    11 to QuestionTranslation(
        title = "Does International Trade Need Special Accounting?",
        paragraphs = listOf(
            "Yes—it focuses on determining functional currency, measuring foreign-currency items, goods in transit, duties, and settlements. Record initial recognition at the transaction rate and retranslate monetary payables at the closing rate. Historical non-monetary inventory remains at transaction cost.",
            "A EUR 1,000 invoice at rate 150 creates a payable of 150,000. At closing rate 153, an FX loss of 3,000 arises. Paying at 152 produces an FX gain of 1,000 versus the closing rate—net FX loss of 2,000.",
            "Do not capitalize FX differences automatically into inventory. Distinguish non-monetary prepayments and documented hedge accounting from ordinary payables. Keep the FX rate source and date. Try Lab 71."
        )
    ),
    12 to QuestionTranslation(
        title = "How Do We Estimate Commercial Damages?",
        paragraphs = listOf(
            "Build a timeline of breach, causation, and outcome, then compare actual cash flows to the but-for scenario. Rely on contracts, confirmed orders, historical margins, and available capacity. Separate direct loss, lost profits, and reasonable mitigation expenses.",
            "A supply disruption hits 100 units with a contribution margin of 30 each. A substitute supplier covers 40 units at the same margin while adding 200 in search costs. Initial estimate: 60 × 30 + 200 = 2,000. Never claim both gross sales and margin.",
            "Test causation, foreseeability, reasonable certainty, and duty to mitigate under applicable law and contract. Discount future losses to valuation date without double-counting risk. UNIDROIT Principles offer a comparative guide, not a court ruling. Try Lab 76."
        )
    ),
    13 to QuestionTranslation(
        title = "What Is Leasing (Crédit-bail)?",
        paragraphs = listOf(
            "Leasing grants the right to use an asset in exchange for periodic payments, often with a purchase option. Check whether an identified asset exists and the customer controls its use. Under IFRS 16, lessees usually recognize a right-of-use asset and lease liability, with exemptions for short-term and low-value leases.",
            "Three annual end-of-year payments of 10,000 discounted at 8% have a present value of approximately 25,770.97. Year 1 interest is 2,061.68 and principal reduction is 7,938.32. Prepayments, incentives, or initial direct costs shift the right-of-use asset.",
            "Include a purchase option if exercise is reasonably certain. Separate depreciation from interest expense. Lessors continue distinguishing finance leases from operating leases. Compare with Lab 74."
        )
    ),
    14 to QuestionTranslation(
        title = "What Does CIF Mean?",
        paragraphs = listOf(
            "Under Incoterms 2020 CIF (Cost, Insurance and Freight), the seller pays freight and minimum insurance to the named destination port, while risk of loss transfers to the buyer once goods are loaded on board the vessel at the shipment port. CIF applies only to sea and inland waterway transport.",
            "If cargo shipped from Marseille to Algiers is damaged at sea after loading, inspect the insurance certificate, exclusions, and bill of lading. Paying freight does not mean the seller retains risk until arrival.",
            "State the port and Incoterms edition explicitly. Default coverage is limited (typically Clause C or equivalent). Do not add freight and insurance twice to a CIF invoice. For multimodal transport, evaluate CIP instead. See Lab 74."
        )
    ),
    15 to QuestionTranslation(
        title = "What Are Debt Obligations?",
        paragraphs = listOf(
            "A debt obligation is a contractual commitment to repay principal and/or scheduled payments, such as a loan or bond. Check maturity schedule, collateral, seniority, currency, coupon, and acceleration clauses. It is a liability for the issuer and an asset for the lender. A CDO is a structured pool backed by debt obligations—narrower than debt in general.",
            "Debt of 100,000 with a 6% coupon requires 6,000 annually prior to maturity in a bullet structure. A 2 percentage-point rise in floating rates across the full balance adds 2,000 per year in debt service.",
            "Compare cash available for debt service against scheduled principal plus interest: 12,000 versus 10,000 equals 1.2× coverage. Pin down the numerator definition per the contract. See Labs 83 and 85."
        )
    ),
    16 to QuestionTranslation(
        title = "Cash Flows & Working Capital",
        paragraphs = listOf(
            "Cash flow measures movement over a period; working capital is a balance at a point in time. In French functional analysis, FRNG (net long-term funding) equals stable resources minus stable uses; BFR (operating working capital need) equals operating inventory plus receivables minus operating payables; net cash equals FRNG minus total working capital need.",
            "Stable resources of 700 minus fixed assets of 500 yield FRNG of 200. Inventory 150 + receivables 100 − payables 80 give BFR of 170, leaving net cash of 30 assuming no other items. New credit sales grow receivables and can drain cash despite accounting profit.",
            "IAS 7 splits cash flows into operating, investing, and financing. Under the indirect method, adjust profit for non-cash items and operating working capital changes—never subtract the entire ending balance. Verify with Lab 80."
        )
    ),
    17 to QuestionTranslation(
        title = "Mutual Fund vs. ETF",
        paragraphs = listOf(
            "Both pool investor funds into a portfolio. Traditional open-end mutual funds typically transact at the next calculated Net Asset Value (NAV), whereas ETF shares trade intraday on an exchange at market prices that may deviate from NAV. Either structure may track an index or be actively managed.",
            "Assets of 10.2 million minus liabilities of 0.2 million across 1 million units yield an NAV of 10 per unit. Trading at 10.20 reflects a 2% premium before commissions and bid-ask spreads.",
            "Compare investment mandate, concentration, expense ratio, tracking error, liquidity, and FX risk. Holding many stocks does not ensure diversification if all belong to one sector. See Lab 87."
        )
    ),
    18 to QuestionTranslation(
        title = "How Is Capital Budgeting Built?",
        paragraphs = listOf(
            "Define the baseline alternative, then project incremental after-tax cash flows over the project's life. Initial outlay covers asset price, installation, working capital build, and opportunity cost. Exclude sunk costs and include cannibalization of existing product sales.",
            "A machine costing 100, installation 10, and extra inventory 15 requires 125 upfront. Annual cash savings of 40 with depreciation of 20 and a 25% tax rate yield operating cash flow of 35 (EBIT 20, tax 5). At exit, add recoverable working capital and net salvage proceeds.",
            "Do not deduct interest twice when discounting unlevered firm cash flows at WACC. Match inflation, currency, and horizon consistently, then run post-implementation reviews. See Labs 72 and 73."
        )
    ),
    19 to QuestionTranslation(
        title = "Choosing Between NPV, IRR & Payback",
        paragraphs = listOf(
            "NPV is the sum of discounted cash flows including the negative initial outlay. IRR is the discount rate making NPV equal zero. Simple payback measures years to recover cost without discounting; discounted payback uses present values.",
            "Investing 100 to receive 60 in Year 1 and 60 in Year 2 yields NPV of 4.13 at 10% and IRR of roughly 13.07%. Simple payback is 1.67 years assuming even cash arrival in Year 2, or 2 years if paid at year-end.",
            "Multiple IRRs can appear whenever cash flow signs flip more than once. For mutually exclusive projects of different scale, inspect NPV, incremental cash flows, and capital limits. Payback ignores cash flows past recovery. Try Lab 73."
        )
    ),
    20 to QuestionTranslation(
        title = "How Do We Read Investment Risk?",
        paragraphs = listOf(
            "Risk is the possibility of outcomes deviating from your objective in a harmful way. Distinguish price, credit, liquidity, currency, concentration, operational, and horizon risk. Volatility alone misses exit friction and permanent capital loss.",
            "A 10,000 position that drops 20% leaves 8,000, requiring a 25% gain just to break even. If that asset is 25% of a portfolio while the rest stays flat, total portfolio value declines 5% before fees.",
            "Stress-test joint shocks, rising correlations, and liquidity freezes. Document your cash loss tolerance and never assume diversification removes systematic risk. Compare Labs 85 and 89."
        )
    ),
    21 to QuestionTranslation(
        title = "How Do We Engineer Assumptions?",
        paragraphs = listOf(
            "Maintain an assumption register specifying each input's definition, unit, source, availability date, owner, range, and change rationale. Lock a base case, then flex one input for sensitivity or a linked bundle for scenario testing.",
            "Price 50, variable cost 30, and fixed cost 10,000 give a break-even of 500 units. Dropping price to 45 pushes break-even to 667 whole units—always check whether plant capacity permits that volume.",
            "Reverse-engineer valuation by asking what growth rate the current price implies. Never feed future information into a prior model or twist assumptions just to hit a desired number. See Lab 81."
        )
    ),
    22 to QuestionTranslation(
        title = "Simple Mean vs. Weighted Average",
        paragraphs = listOf(
            "The arithmetic mean divides the sum of observations by their count. The weighted average multiplies each value by its weight and divides by total weights. First clarify whether each observation represents a unit, a trade, or a day.",
            "Buying 10 units at 20 and 90 units at 30 gives a simple trade average of 25 but a unit weighted average of 29 (total cost 2,900 ÷ 100 units). Moving-average inventory costing differs from periodic costing when purchases and issues interleave.",
            "Never average branch margins equally to estimate group margin—aggregate profits and revenues after eliminations, then divide. Use geometric compounding for multi-period returns. See Lab 98."
        )
    ),
    23 to QuestionTranslation(
        title = "Essential Financial Mathematics",
        paragraphs = listOf(
            "Respect the direction of time: future value of principal P after n periods at rate r is P × (1 + r)ⁿ; discount back by dividing by the same factor. For an ordinary annuity, multiply payment by [1 − (1 + r)⁻ⁿ] ÷ r; at zero rate, simply multiply by n.",
            "A 12% nominal rate compounded monthly equals 1% per month and a 12.68% effective annual rate. An 8% nominal return with 5% inflation yields a real return of 1.08 ÷ 1.05 − 1 = 2.86%.",
            "Always draw a timeline and classify payments as beginning-of-period vs. end-of-period. Moving a margin from 10% to 12% is +2 percentage points and +20% relative growth. Apply Lab 99."
        )
    ),
    24 to QuestionTranslation(
        title = "How Do We Execute Benchmarking?",
        paragraphs = listOf(
            "Select an improvable process and a comparable internal or sector peer. Align numerator, denominator, period, currency, quality, and scale definitions. Separate true operational gaps from business-mix differences.",
            "Processing 1,000 orders costs 12,000 versus a peer benchmark of 9 per order—a gap of 3 per order or 33.33%. If returns processing is included only in your cost, normalize scope before drawing conclusions.",
            "Trace root causes using wait times and error rates. Change one lever at a time and re-measure alongside a quality metric so cost cutting does not degrade service. See Lab 82."
        )
    ),
    25 to QuestionTranslation(
        title = "How Does an Individual Invest Without a Company?",
        paragraphs = listOf(
            "Natural persons can invest directly in their own name. Define goal, horizon, liquidity needs, and loss capacity. In Algeria, consult COSOB-authorized intermediaries (IOBs) about opening securities and linked cash accounts, KYC requirements, and fee schedules.",
            "Read the issuer's prospectus and financial statements. Specify ticker, quantity, order type, validity, and rationale in advance. Keep execution confirmations and reconcile settlements, statements, and dividends. Do not assume a local account enables foreign-market transfers.",
            "Paper example only: a 10,000 budget, 100 fixed fees, and a 600 limit price permit at most 16 shares with 300 cash left over. This is a sizing exercise, not an allocation recommendation."
        )
    ),
    26 to QuestionTranslation(
        title = "Equity vs. Bond",
        paragraphs = listOf(
            "A share represents ownership with a residual claim on net assets, potential voting rights, and non-guaranteed dividends. A bond is a contractual debt claim ranked by seniority and covenant terms. In liquidation, creditors generally rank ahead of common shareholders—though recovery is never guaranteed.",
            "A share bought at 100, sold at 105, and paying a 3 dividend returns 8% before fees. A 1,000 par bond with a 50 coupon trading at 950 has a 5.26% current yield—distinct from yield to maturity (YTM), which accounts for redemption and time.",
            "Track discount rates, duration, and credit risk for bonds; track cash flow expectations, growth, and dilution for equities. See Lab 83."
        )
    ),
    27 to QuestionTranslation(
        title = "Support, Resistance & Volume",
        paragraphs = listOf(
            "Support marks a zone where buying interest previously emerged; resistance marks where selling prevailed. Separate unit volume from traded value and trade count. Draw levels strictly from past data within an explicit timeframe.",
            "Resistance 100, close 102, and volume 15,000 versus an average of 10,000 indicate a descriptive breakout with 1.5× relative volume. If the next session closes at 98, the breakout fails the stay-above rule.",
            "Never treat two indicators derived from the same price series as independent confirmations. Test signals out-of-sample with transaction costs and gaps, and log failures. Try Lab 84."
        )
    ),
    28 to QuestionTranslation(
        title = "What Is Cloud Finance / Crowdfunding?",
        paragraphs = listOf(
            "The term may refer to running finance functions on cloud software (billing, treasury) or raising capital via online crowdfunding platforms. The first is a software delivery model; the second is a funding mechanism covering donation, reward, debt, or equity models.",
            "Twenty users at 10/month cost 2,400/year before migration and setup. A campaign raising 10,000 with a 4% fee nets 9,600 before other costs. All-or-nothing pledges are typically refunded if the goal is missed.",
            "For cloud software, verify data residency, permissions, exportability, and uptime. For crowdfunding, check licensing, disclosures, and backer rights. Lab 86 models both calculations separately."
        )
    ),
    29 to QuestionTranslation(
        title = "What Do We Structure, Price & Tranche?",
        paragraphs = listOf(
            "Identify the underlying risk, who bears it, cash flows, and triggers, then assess scenarios, discounting, default correlation, and liquidity. Splitting a pool into tranches alters the order of loss absorption—it does not eliminate loss.",
            "A 1,000 pool has a first-loss tranche of 80, mezzanine of 120, and the remainder senior. A 150 loss wipes out the first 80, absorbs 70 of mezzanine, and leaves senior untouched. A 250 loss reaches senior by 50.",
            "Expected loss alone is insufficient for pricing—add cost of capital, expenses, uncertainty, and joint-default stress tests. Always verify allocated losses sum to total pool loss. See Lab 85."
        )
    ),
    30 to QuestionTranslation(
        title = "What Is a Stop-Loss Order?",
        paragraphs = listOf(
            "When its trigger price is reached, a standard stop order converts into a market order under broker rules, whereas a stop-limit converts into a limit order. Trigger references vary across markets between last traded price and bid/ask quote.",
            "Holding a share at 100 with a 95 stop sell: if it gaps open at 89, execution may occur near 89 or lower. Adding a 94 limit can leave the position unfilled if no buyer bids 94.",
            "Decide in advance how to respond to gaps or halts. A stop price is never a guaranteed loss cap. Check the exact order types supported by your exchange."
        )
    ),
    31 to QuestionTranslation(
        title = "What Are the Roles of IFSB & AAOIFI?",
        paragraphs = listOf(
            "The Islamic Financial Services Board (IFSB) sets prudential, supervisory, risk-management, and governance standards across Islamic financial sectors. AAOIFI issues Shariah, accounting, auditing, governance, and ethics standards for Islamic financial institutions.",
            "Within an Islamic bank, separate contract-structure compliance documentation from quantitative credit, liquidity, and capital-adequacy assessment. A deal may pass documentary review yet still carry a material liquidity gap.",
            "Start from the local regulator's mandate, effective edition, and activity scope. Never generalize international standards as binding everywhere, nor infer Shariah compliance from a single ratio. Try Lab 88."
        )
    ),
    32 to QuestionTranslation(
        title = "How Do Margin & Leverage Work?",
        paragraphs = listOf(
            "In a partially debt-funded purchase, account equity equals asset value minus debt and accrued costs. Simple leverage equals position value divided by equity—distinct from initial margin on derivatives.",
            "A 10,000 position funded with 6,000 debt drops 20% to 8,000, leaving 2,000 equity—a 50% equity loss and 25% equity ratio. At a 30% maintenance requirement, a cash shortfall of 400 appears assuming constant asset value.",
            "Brokers can raise requirements or liquidate positions contractually, and losses may exceed invested equity. This example does not endorse instrument suitability. See Lab 89."
        )
    ),
    33 to QuestionTranslation(
        title = "How Do We Sell & Settle a Portfolio?",
        paragraphs = listOf(
            "Separate order submission from execution, clearing (netting obligations), and settlement (transferring securities and cash). In portfolio administration, reconciliation also means matching internal books to broker statements.",
            "Selling 30 shares at 80 with a 12 commission yields 2,388 receivable. With a carrying cost of 2,100, pre-tax gain is 288. Reclassify receivable to available cash only upon confirmed settlement.",
            "Since May 28, 2024, most covered US securities settle on T+1 (one business day); do not transfer that cycle to Algeria. Verify local calendars, notices, and partial fills. Try Lab 94."
        )
    ),
    34 to QuestionTranslation(
        title = "What Is a Contract for Difference (CFD)?",
        paragraphs = listOf(
            "A CFD is a derivative where two parties exchange the price difference of an underlying reference asset between open and close times contract size. The trader does not own the underlying share. Returns depend on direction, multiplier, spread, and financing costs.",
            "A long position equal to 50 units moving from 100 to 97 loses 150 before costs. With 20 in fees, net loss is -170. Against 500 margin, that equals -34% return on margin.",
            "Check counterparty risk, forced liquidation, and regulatory jurisdiction. Negative-balance protection varies by region. This explanation is purely mathematical. See Lab 90."
        )
    ),
    35 to QuestionTranslation(
        title = "How Are Moving Averages Calculated?",
        paragraphs = listOf(
            "A Simple Moving Average (SMA) equally weights the last n closes. An Exponential Moving Average (EMA) weights recent closes higher using a common factor of 2 ÷ (n + 1) and requires an explicit seed value. Both lag actual turning points.",
            "For prices 10, 12, and 14, the 3-day SMA is 12. When 19 arrives, 10 drops out so SMA rises to 15. An EMA seeded at 12 with a 0.5 smoothing factor becomes 15.5.",
            "Use consistently adjusted prices and separate warm-up periods from backtest evaluation. Crossovers often whipsaw in sideways markets. See Lab 91."
        )
    ),
    36 to QuestionTranslation(
        title = "What Does RSI Measure?",
        paragraphs = listOf(
            "The Relative Strength Index (RSI) oscillates between 0 and 100, comparing average gains to average absolute losses. Wilder's smoothing initializes with a simple average, then updates each step via (prev × (n − 1) + current) ÷ n.",
            "With average gain 3 and average loss 1, RS is 3 and RSI = 100 − 100 ÷ 4 = 75. Computing 14 initial changes requires 15 closes. Zero losses with positive gains yield 100.",
            "Levels 70 and 30 are analytical conventions; RSI can remain elevated for extended periods. When all prices are flat, the example marks the result undefined. Try Lab 92."
        )
    ),
    37 to QuestionTranslation(
        title = "Handling Multiple Accounting Frameworks",
        paragraphs = listOf(
            "Specify country, entity, and reporting purpose. IFRS covers international financial reporting, US GAAP is the US framework, and PCG is the French chart/standard system. CAS here refers to Chinese Accounting Standards for Business Enterprises (ASBE), and AAOIFI serves Islamic financial institutions.",
            "Map every local account to a group line item recording currency, balance type, entity, and effective date. Separate pure reclassifications from recognition/measurement adjustments in a dedicated, audited adjustment ledger.",
            "A local balance of 200 with a -15 measurement adjustment reports 185 at group level. Never alter the source voucher merely for presentation differences. IFRS does not mandate a global account numbering scheme. Try Lab 56."
        )
    ),
    38 to QuestionTranslation(
        title = "What Is a Stock Screener?",
        paragraphs = listOf(
            "A screener filters securities against explicit rules such as market cap, liquidity, profitability, valuation, or activity exclusions. Lock market, date, currency, and missing-data handling, avoiding look-ahead bias from unpublished reports.",
            "Rule: market cap ≥ 500 and margin ≥ 10%. A firm with cap 600 and margin 8% fails. A firm with cap 700 and missing margin goes to manual review rather than assuming 0%.",
            "Log the pass/fail reason for every ticker and test threshold sensitivity. Passing a screen only flags candidates for deeper research. See Lab 93."
        )
    ),
    39 to QuestionTranslation(
        title = "How Do We Read Bloomberg Terminal Codes?",
        paragraphs = listOf(
            "Identify the security first by name/ticker, exchange, and asset class, then invoke a function: e.g., DES (description), FA (financial analysis), HP (historical prices), and GO to execute.",
            "On paper: type TSLA US Equity, run DES to verify identity, FA to record period and units, and HP for a target session. Note whether prices are adjusted and filings are as-reported or restated.",
            "Always verify functions through Help and subscription entitlements. References to FA and HP in Atlas are educational labels only and do not provide terminal access."
        )
    ),
    40 to QuestionTranslation(
        title = "How Do Exchanges Open & Close?",
        paragraphs = listOf(
            "In a call auction, orders accumulate and clear at a price maximizing executable volume with tie-break rules. Continuous trading matches orders throughout the session. Exchanges may run a separate closing auction or reference-price rule.",
            "At 99: bid 120, ask 50. At 100: bid 100, ask 90. At 101: bid 60, ask 120. Matchable volumes are 50, 90, and 60—so 100 clears this simplified auction.",
            "Algiers Stock Exchange describes fixing auctions for its relevant market. Always check local session calendars, price bands, and unpriced rules rather than importing NYSE assumptions."
        )
    ),
    41 to QuestionTranslation(
        title = "Market Cap, Volume & Turnover",
        paragraphs = listOf(
            "Market capitalization equals share price multiplied by shares outstanding for that class. Volume is the count of shares traded; turnover (value traded) is the sum of trade prices times quantities. Never double-count buyer and seller.",
            "One million shares at 50 equals 50 million market cap. Trades of 100 shares at 49 and 200 shares at 50 yield volume 300, value 14,900, and VWAP 49.67. Do not multiply volume by closing price to approximate exact turnover.",
            "Market cap is not cash inside the company. Distinguish total shares outstanding from free float, and primary issuance from secondary trading. See Lab 95."
        )
    ),
    42 to QuestionTranslation(
        title = "Availability, Pricing & Credit Check",
        paragraphs = listOf(
            "Start with Available-to-Promise (ATP) stock after confirmed receipts and reservations. Apply sequential pricing, discounts, freight, and tax conditions. Compare total customer exposure including the order against the credit limit before release.",
            "With 80 available, an order of 70 at price 100 less 10% discount nets 6,300. Prior exposure of 4,000 against a 10,000 limit causes a 300 breach despite sufficient stock. Route to credit review—do not book revenue on order acceptance.",
            "In software, re-check availability at save time to prevent double-allocating the last unit. Log rule versions and override approvers. Lab 42 models this sequence assuming a full tax-free order."
        )
    ),
    43 to QuestionTranslation(
        title = "Measuring Market Size, Trend & Average Cap",
        paragraphs = listOf(
            "Define the exchange, sector, date, and instrument. Separate equity from debt and limit orders from other accepted types. Read index movement alongside market breadth and liquidity. Cross-sectional average cap divides total equity cap by included lines.",
            "Algiers Stock Exchange data: Apr 15, 2025 (Bulletin 64) showed 739,792,671,900 DZD across 8 main/growth equity lines (~92.47B/line). Dec 13, 2026 (Bulletin 217) showed 687,620,543,940 DZD across 10 lines (~68.76B/line), including non-traded and halted lines.",
            "On Dec 17, 2026 (Bulletin 221), market cap was 684,097,143,940 DZD across 10 lines (~68.41B/line). DZAIRINDEX closed at 3,801.12 (-0.26% daily); equities traded 1,692 shares worth 3,308,896 DZD. Changes in issuer count limit direct comparisons—never infer investor return from market cap alone. See Lab 95."
        )
    ),
    44 to QuestionTranslation(
        title = "What Is the Hujja Project?",
        paragraphs = listOf(
            "This refers to the open-source Python project halhoulmhamed-droid/hujja. It encodes equity screening rules into traceable files and outputs independent results with evidence per methodology (such as AAOIFI or DJIM). Always check rule-file version and data date before comparing.",
            "In the standalone example, debt of 280 divided by market cap 1,000 yields 28%, whereas dividing by total assets 800 yields 35%. The gap reflects the denominator. Hypothetical limits here are not attributed to DJIM or any software release.",
            "Log business activity, source, denominator date, and exception rationale. Missing revenue breakdown requires manual review. Lab 44 illustrates the concept only—it issues no fatwa and fetches no live data."
        )
    ),
    45 to QuestionTranslation(
        title = "What Is Shariah Standard No. 21?",
        paragraphs = listOf(
            "AAOIFI SS 21 addresses financial papers (shares and bonds), issuance, and trading. Do not confuse Shariah Standard numbers with accounting standard numbers. Assess core business activity first, then mixed-company thresholds, instrument rules, and income purification where applicable.",
            "Section 3/4 of the cited text sets separate thresholds of 30% of market cap for interest-bearing borrowing and interest-bearing deposits, and ≤5% of total income from prohibited sources. These operate as a conditional framework—they do not make interest permissible.",
            "Non-permissible income of 40 out of 1,000 equals 4%. That ratio alone is neither a final ruling nor the exact purification amount. Verify the authoritative edition, filing date, and competent Shariah board. See Labs 44 and 88."
        )
    ),
    46 to QuestionTranslation(
        title = "Free Cash Flow & Return on Invested Capital",
        paragraphs = listOf(
            "A common Free Cash Flow (FCF) definition is operating cash flow minus capital expenditures. Unlevered FCFF starts from NOPAT, adds depreciation, and deducts CapEx and incremental operating working capital. State your definition explicitly, especially regarding interest classification.",
            "Operating cash flow of 150 minus CapEx of 60 yields FCF of 90. Operating profit of 100 at a 20% tax rate yields NOPAT of 80. Beginning invested capital 450 and ending 550 average 500, giving ROIC of 16%.",
            "Compare ROIC to a consistent cost of capital across a full cycle. Deferred maintenance artificially lifts FCF, while expansion temporarily depresses it. Do not apply industrial metrics to banks. See Lab 96."
        )
    ),
    47 to QuestionTranslation(
        title = "How Do We Evaluate Advanced Performance?",
        paragraphs = listOf(
            "Transfer pricing allocates revenue and cost between related units. For cross-border related-party deals, tax rules require functional, asset, risk, and comparable analysis under local law. An internal management price does not satisfy tax documentation.",
            "A part costs 40, transfers internally at 60, and sells externally for 100 after 15 finishing cost. Manufacturing profit is 20, distribution profit 25, total 45. Raising the transfer price to 70 shifts 10 between units with zero change to group total pre-tax.",
            "Balance financial, customer, process, and learning indicators with explicit weights. Never let a strong average mask a critical violation. Lab 75 computes both unit profits and a standalone scorecard."
        )
    ),
    48 to QuestionTranslation(
        title = "What Is Fair Value?",
        paragraphs = listOf(
            "Fair value is the price to sell an asset or transfer a liability in an orderly transaction between market participants at the measurement date. IFRS 13 defines how to measure fair value when required or permitted by another standard, starting from the principal (or most advantageous) accessible market.",
            "Highest priority goes to unadjusted quoted prices for identical assets in active markets (Level 1), then observable inputs (Level 2), then unobservable inputs (Level 3). The lowest significant input determines the overall level. A single 110 cash flow in one year at a 10% market rate equals 100.",
            "Document why the market, income, or cost approach was chosen. Do not deduct transaction costs from fair value, and adjust transport costs when location is an asset characteristic. See Lab 79."
        )
    ),
    49 to QuestionTranslation(
        title = "Is Market Price Always Fair Value?",
        paragraphs = listOf(
            "An observed price is strong evidence if it reflects an identical asset in an active, accessible market and an orderly transaction at measurement date. Stale prices, forced liquidations, or differing share rights require scrutiny. Carrying amount depends on the applicable measurement model.",
            "An asset carried at cost of 80 with an identical active quote of 95 may have fair value 95 without booking a 15 gain if the standard mandates cost measurement. Inventory NRV is a distinct concept.",
            "Never choose a higher model output just to improve the balance sheet. Log last-trade date, class rights, liquidity, and pricing source. Lab 100 compares quote vs. model without posting entries."
        )
    ),
    50 to QuestionTranslation(
        title = "Spot, Forward & Futures Contracts",
        paragraphs = listOf(
            "Spot follows the market's standard settlement cycle (not necessarily same-day). A forward is a bilateral OTC agreement locking today's price for future exchange. Futures are standardized exchange-traded contracts typically featuring margin and daily mark-to-market. Options grant a right for a premium.",
            "An importer needing 1,000 FX units locks a forward at 152. If spot at maturity hits 158, the hedge saved 6,000 locally. If spot falls to 148, the importer bears a 4,000 opportunity cost.",
            "The goal is locking exposure cost—check quantity, date matching, and counterparty risk. Hedge accounting requires independent documentation beyond economic rationale. See Lab 101."
        )
    ),
    51 to QuestionTranslation(
        title = "Analyst Portfolio vs. Live Investment Portfolio",
        paragraphs = listOf(
            "An analyst portfolio may mean a watchlist or a model portfolio with dated weights and calls. A live portfolio entails ownership or mandate, cash, custody, settlement, constraints, and trading costs. The first term is not standardized.",
            "A 10% weight was proposed on 100,000, yet execution filled only 6,000—actual exposure stays 6%. Attribute performance gaps separately to decision, execution, cash drag, and fees.",
            "Archive recommendation timestamps and contemporaneous prices; never use closing prices unknown at decision time. Distinguish time-weighted returns from money-weighted investor returns."
        )
    ),
    52 to QuestionTranslation(
        title = "What Is Profitability Analysis (CO-PA) in SAP?",
        paragraphs = listOf(
            "CO-PA analyzes market-segment results across dimensions like product, customer, channel, and region. In S/4HANA, Margin Analysis ties directly to GL accounts and the Universal Journal—differing from classic Costing-based CO-PA value fields depending on configuration.",
            "A customer with 1,000 revenue, 100 discount, 600 COGS, and 80 direct freight contributes 220. Allocating 50 of shared overhead lowers the allocated result to 170.",
            "Trace from source documents, validate characteristic derivations, and reconcile segment totals to the general ledger for the same period and currency. Review unassigned items before judging a customer. See Lab 97."
        )
    ),
    53 to QuestionTranslation(
        title = "What Is the ATLAS Guided Training App?",
        paragraphs = listOf(
            "A local training app built for this lecture series. Its guided edition contains four cases across 19 steps, from workshop funding through portfolio testing. Roles represent handoff accountability—not enterprise authentication. This Supplement 3 app is independent of it.",
            "In Case 2, profit of 37,000 minus receivables increase 48,000 and inventory increase 22,500 explains a -33,500 operating cash flow. In Case 3, an order did not execute because opening price breached the limit.",
            "Review the previous edition's training cases starting from reconciliation, record any hold rationale, and avoid mixing hypothetical workshop figures with real company disclosures."
        )
    ),
    54 to QuestionTranslation(
        title = "What Is the Frappe Framework Approach?",
        paragraphs = listOf(
            "Frappe is a metadata-driven application framework. A DocType defines a document's schema, fields, and behavior, linking automatically to permissions, workflows, lists, and reports. ERPNext is built on Frappe—not every Frappe app is a full ERP.",
            "Design a Purchase Order with header fields (supplier, date) and line items (qty, rate). Compute totals server-side and transition Draft → Review → Approved, enforcing segregation of duties between creator and approver.",
            "Enforce permissions and approval limits on save—never rely on hiding browser buttons for security. Preserve unique IDs, document versions, and cancellation audit trails."
        )
    ),
    55 to QuestionTranslation(
        title = "Useful Extensions Across the Three ERP Platforms",
        paragraphs = listOf(
            "In SAP Fiori, organize role-based apps into Spaces and Pages using KPI tiles and task lists to drill into documents. In Dynamics 365 Finance, configure three-way vendor invoice matching and variance tolerances. In Odoo, tie invoicing directly to journal entries, payments, and bank reconciliation.",
            "Test a case with PO 100, Receipt 90, Invoice 100. Reviewers need the variance source, accountants need posting status, and treasury needs the payment-hold flag.",
            "Before installing any add-on, review compatibility, licensing, module dependencies, permissions, and upgrade migration plans. Explore the three educational perspectives in Lab 102."
        )
    ),
    56 to QuestionTranslation(
        title = "Payment Terms, Controls, Standards & Fees",
        paragraphs = listOf(
            "Terms '2/10 net 30' mean a 2% discount if paid within 10 days; otherwise the full amount is due on day 30. Separate cash discounts from collection fees and FX differences, and check variable-consideration impact under the applicable revenue standard (e.g., IFRS 15).",
            "A 10,000 invoice paid on day 8 nets 9,800 after the 2% discount. A 1% collection fee deducts 98, leaving 9,702 arriving at the bank. Reconcile that against the bank statement and flag any variance.",
            "Track baseline date, due-date calendar, fee rate, rule version, and tolerance caps. Keep group-reporting adjustments independent from bank cash movements. Lab 56 tests late payments, fees, and reconciliations."
        )
    ),
    57 to QuestionTranslation(
        title = "Where Do We Use Optimization?",
        paragraphs = listOf(
            "Formulate a measurable objective, decision variables, and constraints. Accounting minimizes close time while preserving reconciliation; financial engineering minimizes funding cost under liquidity rules; investing balances return, risk, and turnover; software reduces runtime without changing outputs.",
            "Two products contribute 30 and 45 and consume 2 and 4 hours respectively. With 8 hours available and max demand of 3 units for Product A, making 2 of A and 1 of B yields 105—beating 3 units of A alone.",
            "Check feasibility, corner solutions, and assumption sensitivity. Separate model-selection data from evaluation data. Lab 103 enumerates all integer feasible solutions."
        )
    ),
    58 to QuestionTranslation(
        title = "Digital Assets & Markets in Brief",
        paragraphs = listOf(
            "Distinguish central bank digital currencies (CBDCs) and commercial bank deposits from private virtual assets (native coins, tokens, stablecoins). Risk depends on issuer, reserves, liquidity, custody, governance, and fragmented pricing venues.",
            "Theoretical market cap multiplies a reference price by circulating supply, yet the entire supply can rarely be liquidated at the marginal price. A peg dropping from 1.00 to 0.85 represents a 15% drawdown requiring a +17.65% rebound to recover.",
            "In Algeria, Article 6 bis of Law 05-01 (as amended by Law 25-10) prohibits issuing, buying, selling, using, holding, trading, promoting, or operating platforms for virtual assets. Lab 104 is strictly an educational hypothetical risk exercise with no trading."
        )
    )
)
