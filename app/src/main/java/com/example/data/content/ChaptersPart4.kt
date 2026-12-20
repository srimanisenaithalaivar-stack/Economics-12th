package com.example.data.content

import com.example.data.model.ChapterModule
import com.example.data.model.ConceptSection
import com.example.data.model.DataSchedule
import com.example.data.model.DefinitionItem
import com.example.data.model.DifferenceItem
import com.example.data.model.EconomicFormula
import com.example.data.model.PointItem

object ChaptersPart4 {
    val chapters: List<ChapterModule> = listOf(
        // ============================================================
        // MODULE 9: PUBLIC FINANCE IN INDIA
        // ============================================================
        ChapterModule(
            id = 9,
            numberLabel = "CH 09",
            title = "Public Finance in India",
            shortTitle = "Public Finance",
            category = "Macroeconomics",
            estimatedMinutes = 32,
            introWhatItTeaches = "Public Finance studies how the government raises revenue, plans expenditure, borrows debt, and presents its annual Union Budget. It covers Direct vs Indirect Taxes (including GST), Public Expenditure growth causes, Internal vs External Public Debt, and Surplus/Balanced/Deficit Budgets.",
            introWhyItMatters = "Public Finance connects textbook economics directly to India's annual Union Budget, taxes, and government schemes. Distinctions between Public vs Private Finance and Direct vs Indirect Taxes are exam favourites.",
            coreConceptsList = listOf(
                "Meaning & Structure: Public Expenditure, Public Revenue, Public Debt, Fiscal Policy, Financial Administration",
                "Tax Revenue: Direct Taxes (Income Tax, Corporate Tax) vs Indirect Taxes (GST, Customs)",
                "Non-Tax Revenue: Fees, Fines, Penalties, Prices of Public Goods, Special Assessment, Gifts/Grants",
                "Internal vs External Public Debt",
                "Government Budget Types: Balanced, Surplus, Deficit Budget (+ Revenue/Fiscal Deficit)"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c9_sec1",
                    title = "Five Pillars of Public Finance",
                    explanation = "Public Finance covers: (1) Public Expenditure — government spending on defence, highways, education, health, and subsidies (split into Revenue, Capital, Developmental, Non-developmental). (2) Public Revenue — aggregate income from Tax and Non-Tax sources. (3) Public Debt — borrowing from citizens/banks (Internal) or foreign governments/World Bank/IMF (External). (4) Fiscal Policy — using taxation and spending to stabilize growth and employment. (5) Financial Administration — smooth preparation, approval, and audit of the annual Budget.",
                    simpleTerms = "Public Finance is simply the Government's household account—except its goal is public welfare instead of personal profit.",
                    practicalExample = "India's annual Union Budget (presented in Parliament for 1st April–31st March) sets out total expected receipts and planned expenditure.",
                    keyPoints = listOf(
                        "Obligatory functions: Defence, Law & Order.",
                        "Optional functions: Education, Healthcare, Welfare pensions, Infrastructure."
                    )
                ),
                ConceptSection(
                    id = "c9_sec2",
                    title = "Tax Revenue vs Non-Tax Revenue",
                    explanation = "A Tax is a compulsory payment to the government without any direct 'quid pro quo' (equal return). Direct Taxes are paid directly by the person on whom they are levied—burden cannot be shifted (e.g., Income Tax, Wealth Tax, Corporate Tax). Indirect Taxes are levied on goods/services and their burden IS shifted to the final buyer (e.g., GST, Customs Duty). Non-Tax Revenue includes Fees (licence fee), Prices of public services (railway tickets), Special Assessment (charge on landowners benefiting from a new road), Fines/Penalties, Gifts/Grants, and Borrowings.",
                    simpleTerms = "Income tax comes straight from your wallet (cannot pass it on). GST is added to your coffee bill (shopkeeper passes it to you). A traffic challan is a Fine (non-tax).",
                    practicalExample = "GST (Goods and Services Tax), introduced in India on 1 July 2017, replaced multiple indirect taxes with 'One Nation, One Tax'.",
                    keyPoints = listOf(
                        "Direct tax = progressive (higher income pays higher rate), cannot shift burden.",
                        "Indirect tax = regressive tendency (same % for rich and poor), easily shifted."
                    )
                ),
                ConceptSection(
                    id = "c9_sec3",
                    title = "Reasons for Rising Public Expenditure in India",
                    explanation = "Modern governments spend far more than older laissez-faire states due to: rising population, expanding defence needs, rapid urbanization, industrial development, growing democratic institutions, inflation pushing up costs, disaster management, and expanding welfare schemes for health, education, and rural employment.",
                    simpleTerms = "More citizens + modern roads/schools + stronger defence + rising prices = steadily bigger annual government budgets.",
                    practicalExample = "Public spending on digital infrastructure, metro networks, highways, and health insurance has grown rapidly over the past decade.",
                    keyPoints = listOf(
                        "Internal Debt: RBI, Commercial Banks, Government Bonds, Treasury Bills.",
                        "External Debt: World Bank, IMF, ADB, Foreign Governments."
                    )
                ),
                ConceptSection(
                    id = "c9_sec4",
                    title = "Types of Government Budget",
                    explanation = "The Union Budget compares expected Government Receipts (R) and Expenditure (E): (1) Balanced Budget (R = E) — neutral economic impact, praised classically. (2) Surplus Budget (R > E) — useful during high inflation to cool down excess demand. (3) Deficit Budget (E > R) — widely used in developing economies like India during slowdowns or development drives to boost jobs and infrastructure.",
                    simpleTerms = "Earn = Spend (Balanced). Earn > Spend (Surplus — cools inflation). Spend > Earn (Deficit — boosts growth and builds roads).",
                    practicalExample = "India typically adopts a Deficit Budget to fund major capital expenditure like highways, railways, and renewable energy grids.",
                    keyPoints = listOf(
                        "Revenue Account: recurring receipts & expenses.",
                        "Capital Account: asset/liability creating items (loans, infrastructure, disinvestment)."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_9_pub_fin",
                    chapterId = 9,
                    term = "Public Finance",
                    definition = "The branch of economics that studies the income (revenue), expenditure, debt, and financial administration of the government at central, state, and local levels.",
                    simpleMeaning = "Study of how governments earn, spend, and borrow money for society.",
                    keywords = listOf("public revenue", "public expenditure", "public debt", "fiscal policy")
                ),
                DefinitionItem(
                    id = "def_9_tax",
                    chapterId = 9,
                    term = "Tax",
                    definition = "According to Seligman: 'A compulsory contribution from a person to the government without reference to special benefits conferred.'",
                    simpleMeaning = "Mandatory payment to government with no direct personal reward promised.",
                    keywords = listOf("compulsory contribution", "no quid pro quo", "public benefit")
                ),
                DefinitionItem(
                    id = "def_9_budget",
                    chapterId = 9,
                    term = "Government Budget",
                    definition = "An annual financial statement showing estimated receipts and proposed expenditures of the government for the upcoming financial year (Article 112 of the Constitution).",
                    simpleMeaning = "Government's yearly plan of expected income and spending.",
                    keywords = listOf("annual financial statement", "Article 112", "estimated receipts")
                )
            ),
            features = listOf(
                PointItem("Obligatory vs Optional Functions", "Covers core survival functions (defence, law) plus modern welfare (health, education)."),
                PointItem("Welfare Motive", "Unlike private firms chasing profit, public finance targets maximum social advantage."),
                PointItem("Big Scale & Elasticity", "Government decides spending first, then adjusts taxes and borrowing to match."),
                PointItem("Constitutional Mandate", "Presented annually in Parliament (Union) and State Assemblies with strict audits.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_9_pub_priv",
                    chapterId = 9,
                    title = "Public Finance vs Private Finance",
                    leftHeader = "Public Finance",
                    rightHeader = "Private Finance",
                    rows = listOf(
                        Triple("Objective", "Maximum social welfare.", "Maximum personal satisfaction / profit."),
                        Triple("Adjustment", "Estimates expenditure first, adjusts income.", "Checks income first, adjusts expenditure."),
                        Triple("Credit Status", "Very high credit; can borrow internally & externally.", "Limited creditworthiness."),
                        Triple("Secrecy", "Open, published, debated in Parliament.", "Kept private and confidential."),
                        Triple("Currency Power", "Government/RBI can print currency.", "Individuals cannot print currency.")
                    )
                ),
                DifferenceItem(
                    id = "diff_9_direct_indirect",
                    chapterId = 9,
                    title = "Direct Tax vs Indirect Tax",
                    leftHeader = "Direct Tax",
                    rightHeader = "Indirect Tax",
                    rows = listOf(
                        Triple("Burden Shifting", "Cannot be shifted (paid by taxpayer).", "Shifted onto final consumer."),
                        Triple("Base", "Levied on income, profit, or wealth.", "Levied on goods and services."),
                        Triple("Equity", "Progressive (fairer for poor).", "Regressive tendency."),
                        Triple("Examples", "Income Tax, Corporate Tax.", "GST, Customs Duty.")
                    )
                ),
                DifferenceItem(
                    id = "diff_9_int_ext_debt",
                    chapterId = 9,
                    title = "Internal Debt vs External Debt",
                    leftHeader = "Internal Debt",
                    rightHeader = "External Debt",
                    rows = listOf(
                        Triple("Source", "Citizens, commercial banks, RBI inside India.", "Foreign nations, World Bank, IMF, ADB."),
                        Triple("Currency", "Repaid in domestic currency (₹).", "Repaid in foreign currency (e.g., USD)."),
                        Triple("Complexity", "Easier to manage; less pressure on BoP.", "Adds foreign exchange burden.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_9_budget_types",
                    title = "Government Budget Conditions",
                    caption = "Quick comparison of Balanced, Surplus, and Deficit budgets",
                    headers = listOf("Budget Type", "Condition", "Best Used During"),
                    rows = listOf(
                        listOf("Balanced", "Receipts = Expenditure", "Stable economy"),
                        listOf("Surplus", "Receipts > Expenditure", "High inflation"),
                        listOf("Deficit", "Expenditure > Receipts", "Depression / Developing growth")
                    )
                )
            ),
            summaryPoints = listOf(
                "Public Finance rests on Revenue, Expenditure, Debt, Fiscal Policy, and Financial Administration.",
                "Taxes are compulsory without direct return (Direct = non-shiftable; Indirect = shiftable like GST).",
                "Public Finance focuses on maximum social welfare, unlike Private Finance's profit/self-interest.",
                "Internal debt uses domestic ₹; External debt involves foreign lenders & foreign currency.",
                "Surplus budgets fight inflation; Deficit budgets support growth and employment."
            ),
            keyTerms = listOf("Quid Pro Quo", "GST", "Direct Tax", "Indirect Tax", "Special Assessment", "Fiscal Policy", "Internal Debt", "Deficit Budget", "Article 112"),
            lastMinuteTips = listOf(
                "Remember Article 112 of the Constitution refers to the Annual Financial Statement (Union Budget).",
                "In Public vs Private Finance, always highlight 'Expenditure adjusted to Income (Private)' vs 'Income adjusted to Expenditure (Public)'."
            )
        ),

        // ============================================================
        // MODULE 10: MONEY MARKET AND CAPITAL MARKET IN INDIA
        // ============================================================
        ChapterModule(
            id = 10,
            numberLabel = "CH 10",
            title = "Money Market and Capital Market in India",
            shortTitle = "Money & Capital",
            category = "Macroeconomics",
            estimatedMinutes = 35,
            introWhatItTeaches = "India's Financial Market has two wings: the Money Market (short-term funds ≤ 1 year, regulated by RBI) and the Capital Market (long-term funds > 1 year, regulated by SEBI). This chapter covers organized vs unorganized money markets, RBI functions, Commercial Banks, Cooperative Banks, Stock Exchanges, and recent reforms.",
            introWhyItMatters = "Functions of the RBI and Commercial Banks plus the distinction between Money Market and Capital Market are staple board questions that test institutional knowledge of India's financial system.",
            coreConceptsList = listOf(
                "Money Market: Organized (RBI, Commercial Banks, Co-op Banks, DFIs, DFHI) vs Unorganized (Indigenous Bankers, Moneylenders)",
                "Functions of Reserve Bank of India (RBI) — Note Issue, Banker to Govt, Banker's Bank, Credit Control",
                "Functions of Commercial Banks — Primary (Deposits & Loans) & Secondary (Agency & Utility)",
                "Capital Market: Govt Securities, Industrial Securities (Primary & Secondary), DFIs, Financial Intermediaries",
                "Role of SEBI & Stock Exchanges (BSE, NSE)",
                "Problems & Reforms in Indian Money and Capital Markets"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c10_sec1",
                    title = "Money Market: Organized vs Unorganized Sector",
                    explanation = "The Money Market deals in short-term lending and borrowing (maturity up to 1 year) using high-liquidity near-money assets like Treasury Bills, Commercial Paper (CP), Certificates of Deposit (CD), and Call Money. India's Organized Sector includes RBI, Commercial Banks, Cooperative Banks, Development Financial Institutions (DFIs), and Discount and Finance House of India (DFHI). The Unorganized Sector lacks RBI regulation and includes indigenous bankers, traditional moneylenders, and unregulated chit funds/nidhis.",
                    simpleTerms = "Money Market is for quick short-term cash needs (days to 1 year). Capital Market is for big long-term investments (shares, bonds, 5–20 year loans).",
                    practicalExample = "A bank borrowing overnight funds in the Call Money Market to meet cash reserve rules uses the Money Market.",
                    keyPoints = listOf(
                        "Instruments: Call Money, Treasury Bills (T-Bills), Commercial Paper (CP), Certificates of Deposit (CD), Trade Bills."
                    )
                ),
                ConceptSection(
                    id = "c10_sec2",
                    title = "Functions of Reserve Bank of India (RBI)",
                    explanation = "Established in 1935 (nationalized in 1949), the RBI is India's Central Bank and apex regulator of the Money Market. Core functions: (1) Issue of Currency Notes (sole authority except ₹1 notes & coins issued by Ministry of Finance). (2) Banker to the Government (manages accounts, debt, advises policy). (3) Banker's Bank & Lender of Last Resort (holds CRR reserves, lends during crises). (4) Custodian of Foreign Exchange Reserves (stabilizes ₹). (5) Controller of Credit via Quantitative tools (Bank Rate, Repo/Reverse Repo, CRR, SLR, Open Market Operations) and Qualitative tools (Margin requirements, Credit rationing, Moral suasion).",
                    simpleTerms = "RBI is the 'banker of banks' and referee of India's money supply—controlling inflation and ensuring banks stay safe.",
                    practicalExample = "When inflation rises, RBI hikes the Repo Rate so borrowing gets costlier and excess spending cools down.",
                    keyPoints = listOf(
                        "Quantitative Tools: Repo, Reverse Repo, Bank Rate, CRR, SLR, OMO.",
                        "Qualitative Tools: Margin requirement, Credit rationing, Moral suasion, Direct action."
                    )
                ),
                ConceptSection(
                    id = "c10_sec3",
                    title = "Functions of Commercial Banks",
                    explanation = "Commercial banks act as financial intermediaries linking savers and borrowers. Primary Functions: (a) Accepting Deposits — Demand Deposits (Savings, Current) and Time Deposits (Fixed Deposit, Recurring Deposit); (b) Advancing Loans — Term loans, Cash Credit, Overdraft, Discounting bills of exchange. Secondary Functions: Agency functions (collecting cheques, standing instructions, dividend collection) and Utility functions (lockers, DEMAT, foreign exchange, letters of credit, ATM/UPI services).",
                    simpleTerms = "Banks take safe deposits from savers, lend money to businesses/families, and offer convenient everyday payment and locker services.",
                    practicalExample = "Overdraft lets current-account business owners temporarily withdraw more than their balance.",
                    keyPoints = listOf(
                        "Primary = Deposits + Loans.",
                        "Secondary = Agency + General Utility Services."
                    )
                ),
                ConceptSection(
                    id = "c10_sec4",
                    title = "Capital Market & SEBI in India",
                    explanation = "The Capital Market mobilizes long-term equity and debt funds (> 1 year) for industrial growth and government projects. It comprises: (1) Government Securities Market (gilt-edged bonds). (2) Industrial Securities Market — split into Primary Market (new IPOs raising fresh capital) and Secondary Market (Stock Exchanges like BSE & NSE trading existing shares). (3) Development Financial Institutions (IFCI, ICICI, SFC, IIBI). (4) Financial Intermediaries (Merchant Banks, Mutual Funds, Leasing, Venture Capital). SEBI (Securities and Exchange Board of India) regulates the Capital Market to protect investors and ensure transparent trading.",
                    simpleTerms = "Buying a brand-new company share during its IPO = Primary Market. Buying/selling Reliance or TCS shares on NSE = Secondary Market.",
                    practicalExample = "Demat accounts and T+1 settlement systems modernized India's stock exchanges and eliminated paper share fraud.",
                    keyPoints = listOf(
                        "BSE (Bombay Stock Exchange) — Sensex; NSE (National Stock Exchange) — Nifty 50.",
                        "SEBI established in 1988, statutory powers granted in 1992."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_10_money_mkt",
                    chapterId = 10,
                    term = "Money Market",
                    definition = "A market for lending and borrowing short-term financial assets (maturity up to one year) that are close substitutes for money.",
                    simpleMeaning = "Short-term cash market (up to 1 year), supervised by RBI.",
                    keywords = listOf("short-term", "near-money", "liquidity", "RBI")
                ),
                DefinitionItem(
                    id = "def_10_capital_mkt",
                    chapterId = 10,
                    term = "Capital Market",
                    definition = "A market for long-term funds—both equity and debt—required by businesses and the government for more than one year.",
                    simpleMeaning = "Long-term investment market (shares, bonds, > 1 year), regulated by SEBI.",
                    keywords = listOf("long-term", "equity and debt", "stock exchange", "SEBI")
                ),
                DefinitionItem(
                    id = "def_10_crr",
                    chapterId = 10,
                    term = "Cash Reserve Ratio (CRR)",
                    definition = "The minimum percentage of a commercial bank's total deposits that it must keep as cash reserves with the Reserve Bank of India.",
                    simpleMeaning = "Safety cash parked by every bank inside RBI.",
                    keywords = listOf("minimum percentage", "cash with RBI", "credit control")
                )
            ),
            features = listOf(
                PointItem("Money Market Dichotomy", "Co-existence of regulated organized banks alongside unregulated moneylenders."),
                PointItem("Seasonal Stringency", "Demand for money spikes sharply during India's busy harvest/festival season."),
                PointItem("SEBI Investor Protection", "Regulates insider trading, brokers, IPO disclosures, and electronic settlement."),
                PointItem("Modern Reforms", "Introduction of RTGS/NEFT/UPI, Screen-based NSE/BSE trading, DFHI, CP, CD, and Demat accounts.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_10_money_capital",
                    chapterId = 10,
                    title = "Money Market vs Capital Market",
                    leftHeader = "Money Market",
                    rightHeader = "Capital Market",
                    rows = listOf(
                        Triple("Tenure", "Short-term (up to 1 year).", "Long-term (more than 1 year)."),
                        Triple("Regulator", "Reserve Bank of India (RBI).", "SEBI."),
                        Triple("Instruments", "T-Bills, Call Money, CP, CD, Trade Bills.", "Shares, Debentures, Govt Bonds."),
                        Triple("Purpose", "Working capital / temporary liquidity.", "Fixed capital / expansion / infrastructure."),
                        Triple("Risk & Return", "Lower risk, modest return, very high liquidity.", "Higher risk, higher potential return.")
                    )
                ),
                DifferenceItem(
                    id = "diff_10_primary_sec",
                    chapterId = 10,
                    title = "Primary Market vs Secondary Market",
                    leftHeader = "Primary Market",
                    rightHeader = "Secondary Market",
                    rows = listOf(
                        Triple("Securities Traded", "Fresh / new issues (IPOs).", "Already issued existing securities."),
                        Triple("Parties", "Company directly sells to investors.", "Investors trade with each other (BSE/NSE)."),
                        Triple("Price", "Fixed by company / book building.", "Determined by market demand & supply.")
                    )
                )
            ),
            summaryPoints = listOf(
                "Money Market = short-term (<1 yr), regulated by RBI (T-Bills, CP, CD, Call Money).",
                "Capital Market = long-term (>1 yr), regulated by SEBI (Shares, Bonds, IPOs, BSE/NSE).",
                "RBI controls credit using Quantitative (CRR, SLR, Repo, OMO) and Qualitative tools (Margin, Moral Suasion).",
                "Commercial Banks perform Primary (Deposits, Loans) and Secondary (Agency, Utility) functions.",
                "Financial reforms (DFHI, SEBI 1992, Demat, RTGS/UPI) transformed India's financial infrastructure."
            ),
            keyTerms = listOf("RBI", "SEBI", "CRR", "SLR", "Repo Rate", "DFHI", "Commercial Paper", "Treasury Bills", "Primary Market", "Demat"),
            lastMinuteTips = listOf(
                "Note the classic MCQ trap: ₹1 notes and all coins in India are issued by the MINISTRY OF FINANCE, NOT the RBI.",
                "Always pair RBI = 1935 (Nationalized 1949) and SEBI Statutory Act = 1992."
            )
        ),

        // ============================================================
        // MODULE 11: FOREIGN TRADE OF INDIA
        // ============================================================
        ChapterModule(
            id = 11,
            numberLabel = "CH 11",
            title = "Foreign Trade of India",
            shortTitle = "Foreign Trade",
            category = "Macroeconomics",
            estimatedMinutes = 26,
            introWhatItTeaches = "The final chapter connects India's economy to the global stage. It covers Internal vs International Trade, 3 Types of Foreign Trade (Import, Export, Entrepot), the crucial Role of Foreign Trade in development, India's changing Composition & Direction of trade since Independence, and Balance of Trade vs Balance of Payments.",
            introWhyItMatters = "Distinguishing Internal vs Foreign Trade, Import/Export/Entrepot definitions, and Balance of Trade vs Balance of Payments are high-scoring, easy-to-remember questions that let you finish the board paper strongly.",
            coreConceptsList = listOf(
                "Internal (Domestic) Trade vs International (Foreign) Trade",
                "3 Types: Import Trade, Export Trade, Entrepot Trade",
                "Role of Foreign Trade (Foreign Exchange, Investment, Division of Labour, Price Stability, Employment)",
                "Composition of India's Foreign Trade (Shift from primary goods to manufactured/engineering/IT)",
                "Direction of India's Trade (From UK dependency to diversified USA, UAE, China, EU, ASEAN)",
                "Balance of Trade (BOT) vs Balance of Payments (BOP)"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c11_sec1",
                    title = "Three Types of Foreign Trade",
                    explanation = "International trade operates across sovereign borders in three forms: (1) Import Trade — purchasing goods and services from another country (e.g., India importing crude oil from Iraq/UAE or electronic components). (2) Export Trade — selling domestically produced goods and services abroad (e.g., India exporting pharmaceuticals, textiles, IT services, spices). (3) Entrepot Trade — importing goods from one country primarily to re-export them to another country after minimal processing or repacking (e.g., Singapore or India importing raw diamonds from Africa and exporting cut/polished diamonds globally).",
                    simpleTerms = "Import = buying IN. Export = selling OUT. Entrepot = buying from Country A and reselling to Country B.",
                    practicalExample = "India imports rough uncut diamonds, polishes them in Surat, and re-exports them to Europe and the USA (Entrepot-style trade).",
                    keyPoints = listOf(
                        "Import = inflow of goods, outflow of foreign currency.",
                        "Export = outflow of goods, inflow of foreign currency.",
                        "Entrepot = re-export trade."
                    )
                ),
                ConceptSection(
                    id = "c11_sec2",
                    title = "Composition and Direction Trends Since 1991",
                    explanation = "At Independence, India exported mainly raw agricultural goods (tea, jute, cotton) and imported manufactured British products. Today's Composition shows dramatic diversification: major EXPORTS include engineering goods, petroleum products, gems & jewellery, pharmaceuticals, chemicals, readymade garments, and IT/software services; major IMPORTS include crude oil & petroleum, gold & silver, electronic goods, machinery, and fertilizers. In Direction, India moved far beyond colonial reliance on the UK to strong diversified partners including the USA, UAE, China, Saudi Arabia, EU, and ASEAN nations.",
                    simpleTerms = "India transformed from selling mostly raw crops to the UK into exporting medicines, cars, software, and refined fuel worldwide.",
                    practicalExample = "The 1991 LPG reforms (Liberalization, Privatization, Globalization) accelerated India's global trade integration.",
                    keyPoints = listOf(
                        "Post-1991 trade shifted strongly toward high-value manufactured goods and services.",
                        "Rising port infrastructure (JNPT, Mundra, Chennai) and SEZs strengthened logistics."
                    )
                ),
                ConceptSection(
                    id = "c11_sec3",
                    title = "Balance of Trade (BOT) vs Balance of Payments (BOP)",
                    explanation = "Balance of Trade (BOT) records ONLY the difference between a country's visible Merchandise Exports and Imports (BOT = X − M) over a year. It can be Favourable/Surplus (X > M), Unfavourable/Deficit (X < M), or Balanced (X = M). Balance of Payments (BOP) is a far broader, comprehensive systematic record of ALL economic transactions—visible goods, invisible services (IT, tourism), income transfers, and capital flows (FDI, loans)—between residents of a country and the rest of the world.",
                    simpleTerms = "BOT counts ONLY physical cargo boxes (goods). BOP counts cargo boxes + software services + tourism + foreign investments + loans!",
                    practicalExample = "India frequently records a Balance of Trade deficit (due to oil and gold imports), partially cushioned by massive IT service exports and NRI remittances inside the Balance of Payments.",
                    keyPoints = listOf(
                        "BOT is a narrow component INSIDE BOP.",
                        "BOP always balances in an accounting sense via capital flows/reserves."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_11_entrepot",
                    chapterId = 11,
                    term = "Entrepot Trade",
                    definition = "The purchase of goods and services from one country followed by re-exporting them to another country after sorting, repacking, or minor processing.",
                    simpleMeaning = "Importing from one nation only to sell again to another nation.",
                    keywords = listOf("re-export", "one country to another", "minimal processing")
                ),
                DefinitionItem(
                    id = "def_11_bot",
                    chapterId = 11,
                    term = "Balance of Trade (BOT)",
                    definition = "The difference between the monetary value of a country's visible merchandise exports and visible merchandise imports during a given period (BOT = X − M).",
                    simpleMeaning = "Exports minus Imports of physical goods only.",
                    keywords = listOf("visible goods", "exports minus imports", "narrow concept")
                ),
                DefinitionItem(
                    id = "def_11_bop",
                    chapterId = 11,
                    term = "Balance of Payments (BOP)",
                    definition = "A systematically constructed record of all economic transactions (visible goods, invisible services, transfers, and capital flows) between a country's residents and the rest of the world in a given year.",
                    simpleMeaning = "Complete global financial ledger covering goods, services, and capital.",
                    keywords = listOf("all economic transactions", "visible and invisible", "capital flows")
                )
            ),
            features = listOf(
                PointItem("To Earn Foreign Exchange", "Exports bring vital USD/EUR needed to import crude oil, machinery, and defence tech."),
                PointItem("Encourages Investment", "Access to large global markets motivates domestic and foreign investors (FDI)."),
                PointItem("Division of Labour & Specialization", "Countries specialize in what they produce most efficiently (comparative advantage)."),
                PointItem("Price Stability", "Imports ease domestic shortages while exports absorb surplus stock."),
                PointItem("Employment & Reputation", "Export industries create millions of jobs and build global brand trust.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_11_int_ext_trade",
                    chapterId = 11,
                    title = "Internal Trade vs International Trade",
                    leftHeader = "Internal (Domestic) Trade",
                    rightHeader = "International (Foreign) Trade",
                    rows = listOf(
                        Triple("Boundaries", "Takes place within national borders.", "Crosses sovereign national borders."),
                        Triple("Currency", "Single domestic currency (₹).", "Multiple foreign currencies involved."),
                        Triple("Mobility", "High labour & capital mobility.", "Restricted factor mobility."),
                        Triple("Regulations", "Uniform domestic laws/GST.", "Tariffs, quotas, customs, visas.")
                    )
                ),
                DifferenceItem(
                    id = "diff_11_bot_bop",
                    chapterId = 11,
                    title = "Balance of Trade (BOT) vs Balance of Payments (BOP)",
                    leftHeader = "Balance of Trade (BOT)",
                    rightHeader = "Balance of Payments (BOP)",
                    rows = listOf(
                        Triple("Scope", "Narrow concept (part of BOP).", "Broad, comprehensive concept."),
                        Triple("Items Included", "Only visible physical goods.", "Visible goods + Invisible services + Capital flows."),
                        Triple("Balance Status", "Can be surplus, deficit, or balanced.", "Always balances in accounting terms."),
                        Triple("Economic Picture", "Partial picture of external position.", "True, complete picture of external strength.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_11_india_trade",
                    title = "India's Trade Composition Snapshot",
                    caption = "Key categories defining modern Indian foreign trade",
                    headers = listOf("Category", "Major Items"),
                    rows = listOf(
                        listOf("Major Exports", "Engineering goods, Petroleum products, Gems & Jewellery, Pharma, Textiles, IT Services"),
                        listOf("Major Imports", "Crude Oil, Gold & Silver, Electronics, Capital Machinery, Fertilizers")
                    )
                )
            ),
            formulas = listOf(
                EconomicFormula(
                    id = "form_11_bot",
                    chapterId = 11,
                    title = "Balance of Trade Formula",
                    expression = "BOT = X − M",
                    symbols = listOf("X = Value of visible merchandise exports", "M = Value of visible merchandise imports"),
                    whenToUse = "X > M = Surplus; X = M = Balanced; X < M = Deficit.",
                    commonMistake = "Do NOT mix IT services or remittances into BOT — those belong in BOP."
                )
            ),
            summaryPoints = listOf(
                "Foreign Trade consists of Import, Export, and Entrepot (re-export) trade.",
                "Essential for earning foreign exchange, encouraging FDI, specialization, employment, and price stability.",
                "Post-1991, India diversified exports toward engineering, pharma, chemicals, and IT services.",
                "BOT covers visible goods only (X − M); BOP covers ALL goods, services, transfers, and capital flows."
            ),
            keyTerms = listOf("Import", "Export", "Entrepot", "BOT", "BOP", "Visible Goods", "Invisible Services", "Direction of Trade", "Composition of Trade", "FDI"),
            lastMinuteTips = listOf(
                "In 'Role of Foreign Trade' 4-mark answers, write a crisp 1-line intro linking globalization + 5 headed bullet points with bolded keywords.",
                "Always give the diamond cutting/re-export example for Entrepot Trade."
            )
        )
    )
}
