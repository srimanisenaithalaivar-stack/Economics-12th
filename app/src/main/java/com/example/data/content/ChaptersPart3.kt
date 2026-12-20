package com.example.data.content

import com.example.data.model.ChapterModule
import com.example.data.model.ConceptSection
import com.example.data.model.DataSchedule
import com.example.data.model.DefinitionItem
import com.example.data.model.DifferenceItem
import com.example.data.model.EconomicFormula
import com.example.data.model.PointItem

object ChaptersPart3 {
    val chapters: List<ChapterModule> = listOf(
        // ============================================================
        // MODULE 7: INDEX NUMBERS
        // ============================================================
        ChapterModule(
            id = 7,
            numberLabel = "CH 07",
            title = "Index Numbers",
            shortTitle = "Index Numbers",
            category = "Macroeconomics",
            estimatedMinutes = 30,
            introWhatItTeaches = "Index Numbers are known as 'Barometers of Economic Activity'. This chapter explains how economists measure average changes in prices, quantities, and monetary values over time using Simple and Weighted Index Numbers (including Laspeyres & Paasche), the steps to construct an index, significance, and limitations.",
            introWhyItMatters = "Index Numbers frequently appear as BOTH numerical calculation problems (4 marks) AND theory answers on steps, significance, and limitations. Zero arithmetic mistakes here directly protect your highest possible score.",
            coreConceptsList = listOf(
                "Features of Index Numbers (Statistical device, Specialized average, Percentages, Barometer)",
                "4 Types: Price Index, Quantity Index, Value Index, Special Purpose Index",
                "Simple (Unweighted) vs Weighted Index Numbers (Laspeyres & Paasche)",
                "7 Steps in the Construction of Index Numbers",
                "Significance & Limitations of Index Numbers"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c7_sec1",
                    title = "Types of Index Numbers",
                    explanation = "Index numbers serve specific tracking goals: (1) Price Index Number measures general changes in prices of a basket of goods (e.g., CPI, WPI). (2) Quantity Index Number measures changes in physical volume of output, imports, or exports (e.g., Index of Industrial Production). (3) Value Index Number measures combined changes in total monetary value (Price × Quantity). (4) Special Purpose Index tracks targeted areas like Stock Market Sensex/Nifty, Import-Export indices, or Agricultural Productivity.",
                    simpleTerms = "Price Index checks if things got costlier. Quantity Index checks if factories made more units. Value Index checks if the total sales bill grew.",
                    practicalExample = "If India's Consumer Price Index (CPI) moves from base 100 to 106, average household living costs increased by 6%.",
                    keyPoints = listOf(
                        "Base year index value is ALWAYS taken as 100.",
                        "Expressed in percentages (though the '%' sign is conventionally omitted)."
                    )
                ),
                ConceptSection(
                    id = "c7_sec2",
                    title = "Simple vs Weighted Index Numbers",
                    explanation = "Simple (Unweighted) Index Numbers give equal importance to every commodity—even salt and wheat! Because households spend far more on rice/rent than on pepper, economists prefer Weighted Index Numbers that assign weights (q₀ or q₁) reflecting relative importance. Laspeyres uses BASE YEAR quantities (q₀) as weights. Paasche uses CURRENT YEAR quantities (q₁) as weights.",
                    simpleTerms = "Unweighted treats a ₹5 matchbox the same as ₹10,000 rent. Weighted gives heavier voice to items people actually buy more of.",
                    practicalExample = "Laspeyres Index: P₀₁(L) = (Σp₁q₀ / Σp₀q₀) × 100. Paasche Index: P₀₁(P) = (Σp₁q₁ / Σp₀q₁) × 100.",
                    keyPoints = listOf(
                        "Memory hook: 'L' for Laspeyres = Last/Base year (q₀); 'P' for Paasche = Present/Current year (q₁)."
                    )
                ),
                ConceptSection(
                    id = "c7_sec3",
                    title = "7 Steps in Construction of Index Numbers",
                    explanation = "Constructing a reliable index requires seven disciplined steps: (1) Purpose of the index number (wholesale vs retail prices). (2) Selection of a NORMAL base year (free from wars, droughts, or abnormal booms). (3) Selection of representative items (widely consumed, standardized). (4) Selection of reliable price quotations (authentic market sources). (5) Choice of a suitable average (usually arithmetic mean or geometric mean). (6) Assigning proper weights (value weights or quantity weights). (7) Selection of an appropriate formula (Simple, Laspeyres, Paasche, etc.).",
                    simpleTerms = "Plan the goal → pick a normal starting year → choose common items → collect real prices → pick an average → weigh important items → apply the formula.",
                    practicalExample = "A drought year or pandemic lockdown year is NEVER chosen as a base year because its prices are abnormal.",
                    keyPoints = listOf(
                        "Base year must be normal, free from calamities, and not too far in the past."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_7_index",
                    chapterId = 7,
                    term = "Index Number",
                    definition = "A statistical device designed to measure relative changes in an economic variable or a group of related variables over time, place, or other characteristics.",
                    simpleMeaning = "A statistical percentage gauge showing how much prices, output, or value changed relative to a base year (100).",
                    keywords = listOf("statistical device", "relative changes", "group of variables", "barometer")
                ),
                DefinitionItem(
                    id = "def_7_base_year",
                    chapterId = 7,
                    term = "Base Year",
                    definition = "The normal reference year with which changes in the current year are compared; its index value is always assumed to be 100.",
                    simpleMeaning = "The starting normal year set at 100 for comparison.",
                    keywords = listOf("reference year", "normal year", "100", "denoted by 0")
                )
            ),
            features = listOf(
                PointItem("Statistical Device", "Measures quantitative changes in economic data systematically."),
                PointItem("Specialized Average", "Summarizes variables expressed in different physical units (kg, litres, metres)."),
                PointItem("Expressed in Percentages", "Base year equals 100; current changes show % rise or fall."),
                PointItem("Barometers of Economic Activity", "Reflects booms, inflation, recessions, and growth trends."),
                PointItem("Single or Group Variables", "Tracks either one item (univariate) or a basket (composite).")
            ),
            advantages = listOf(
                PointItem("Framing Suitable Policies", "Guides government on Dearness Allowance (DA), wages, inflation targeting, and subsidies."),
                PointItem("Studying Economic Trends", "Measures long-term changes in production, exports, imports, and national income."),
                PointItem("Forecasting Future Activity", "Businesses use trend indices to plan expansion and inventory."),
                PointItem("Deflating Data", "Converts Nominal Income into Real Income by adjusting for inflation.")
            ),
            disadvantages = listOf(
                PointItem("Based on Samples", "Not every good or market is included—sampling errors can distort results."),
                PointItem("Bias in Data", "Poor base year choice or manipulated price quotes cause inaccurate figures."),
                PointItem("Misuse of Index", "Using a wholesale index to measure retail cost of living gives misleading conclusions."),
                PointItem("Arbitrary Weights", "Choosing quantity weights involves judgement that differs across economists."),
                PointItem("Ignores Quality Changes", "A ₹15,000 phone today performs far better than a ₹15,000 phone ten years ago, which price indices miss.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_7_simple_weighted",
                    chapterId = 7,
                    title = "Simple vs Weighted Index Numbers",
                    leftHeader = "Simple (Unweighted)",
                    rightHeader = "Weighted Index",
                    rows = listOf(
                        Triple("Importance", "Every commodity gets equal importance.", "Weights assigned by relative importance."),
                        Triple("Accuracy", "Less realistic for household budgets.", "Far more accurate and reliable."),
                        Triple("Examples", "Simple Aggregate Price Index.", "Laspeyres and Paasche Index Numbers.")
                    )
                ),
                DifferenceItem(
                    id = "diff_7_lasp_paas",
                    chapterId = 7,
                    title = "Laspeyres vs Paasche Price Index",
                    leftHeader = "Laspeyres Index",
                    rightHeader = "Paasche Index",
                    rows = listOf(
                        Triple("Weights Used", "Base year quantities (q₀).", "Current year quantities (q₁)."),
                        Triple("Formula", "(Σp₁q₀ / Σp₀q₀) × 100", "(Σp₁q₁ / Σp₀q₁) × 100"),
                        Triple("Cost/Ease", "Easier & cheaper to update yearly.", "Requires new quantity survey every year.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_7_summary_calc",
                    title = "Notation Cheat Sheet",
                    caption = "Standard subscripts used in Maharashtra HSC Board numericals",
                    headers = listOf("Symbol", "Meaning"),
                    rows = listOf(
                        listOf("0", "Base Year (e.g., p₀, q₀)"),
                        listOf("1", "Current Year (e.g., p₁, q₁)"),
                        listOf("P₀₁", "Price Index of year 1 relative to year 0"),
                        listOf("Q₀₁", "Quantity Index of year 1 relative to year 0"),
                        listOf("V₀₁", "Value Index of year 1 relative to year 0")
                    )
                )
            ),
            formulas = listOf(
                EconomicFormula(
                    id = "form_7_all",
                    chapterId = 7,
                    title = "Core Index Number Formulas",
                    expression = "P₀₁ = (Σp₁ / Σp₀) × 100\nQ₀₁ = (Σq₁ / Σq₀) × 100\nV₀₁ = (Σp₁q₁ / Σp₀q₀) × 100\nLaspeyres: (Σp₁q₀ / Σp₀q₀) × 100\nPaasche:   (Σp₁q₁ / Σp₀q₁) × 100",
                    symbols = listOf("p₀, q₀ = Base year price & quantity", "p₁, q₁ = Current year price & quantity"),
                    whenToUse = "Always verify which formula matches the columns provided in the exam table.",
                    commonMistake = "Forgetting to multiply by 100 at the end!"
                )
            ),
            summaryPoints = listOf(
                "Index numbers are 'barometers of economic activity' with base year fixed at 100.",
                "Four types: Price, Quantity, Value, and Special Purpose index numbers.",
                "Weighted indices (Laspeyres with q₀, Paasche with q₁) outperform simple unweighted indices.",
                "Seven steps govern construction, starting from purpose and selecting a normal base year.",
                "Limitations include sample bias, quality-change blindness, and misuse across contexts."
            ),
            keyTerms = listOf("Barometer", "Base Year", "Current Year", "Laspeyres", "Paasche", "Quantity Index", "Value Index", "CPI", "WPI", "Sensex"),
            lastMinuteTips = listOf(
                "Always show the summation row (Σ) cleanly inside a neat table before plugging totals into the formula.",
                "Interpret the final index in one short line: e.g., 'P₀₁ = 125 shows a 25% rise in prices.'"
            )
        ),

        // ============================================================
        // MODULE 8: NATIONAL INCOME
        // ============================================================
        ChapterModule(
            id = 8,
            numberLabel = "CH 08",
            title = "National Income",
            shortTitle = "National Income",
            category = "Macroeconomics",
            estimatedMinutes = 38,
            introWhatItTeaches = "National Income measures the total value of final goods and services produced by a country in one financial year. This chapter explains its features, circular flow of income, key aggregates (GDP, GNP, NDP, NNP), three measurement methods (Output, Income, Expenditure), and practical & theoretical difficulties.",
            introWhyItMatters = "National Income is the core pillar of Macroeconomics. Expect 4- and 6-mark questions on Output/Income/Expenditure methods, precautions against double counting, and difficulties measuring National Income in developing economies like India.",
            coreConceptsList = listOf(
                "Features of National Income (Macro, Final Goods Only, Flow, Monetary Value, Financial Year)",
                "Two-Sector Circular Flow of Income (Real Flow vs Money Flow)",
                "Four Aggregates: GDP, GNP, NDP, NNP (+ formula conversions)",
                "Three Methods: Output/Product Method, Income Method, Expenditure Method",
                "Precautions (Double Counting, Transfer Payments, Second-hand goods)",
                "Theoretical & Practical Difficulties in Measurement"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c8_sec1",
                    title = "Four Core Aggregates of National Income",
                    explanation = "Macroeconomics measures national output through four linked totals: (1) GDP (Gross Domestic Product) = value of final goods & services produced within domestic geographical territory before deducting depreciation. (2) GNP (Gross National Product) = GDP + Net Factor Income from Abroad (R − P). (3) NDP (Net Domestic Product) = GDP − Depreciation. (4) NNP (Net National Product) = GNP − Depreciation (also called true National Income at factor cost).",
                    simpleTerms = "'Domestic' asks WHERE it was made (inside India's borders). 'National' asks WHO made it (Indian residents anywhere). 'Gross → Net' simply means subtracting Depreciation (wear & tear).",
                    practicalExample = "A foreign company's factory operating in Pune counts in India's GDP (inside India), NOT in India's GNP once profits go abroad.",
                    keyPoints = listOf(
                        "GDP = C + I + G + (X − M).",
                        "GNP = GDP + (R − P).",
                        "NDP = GDP − D.",
                        "NNP = GNP − D."
                    )
                ),
                ConceptSection(
                    id = "c8_sec2",
                    title = "Three Methods of Measuring National Income",
                    explanation = "Every rupee spent becomes someone's income from producing goods—so all three methods give the SAME total conceptually: (1) Output (Product / Inventory) Method: sum final value of goods/services (OR sum Value Added at each stage to avoid double counting). (2) Income (Factor Cost) Method: NI = Rent + Wages + Interest + Profit + Mixed Income + Net Income from Abroad. Excludes transfer payments (pensions, scholarships). (3) Expenditure Method: NI = C + I + G + (X − M) + (R − P) − D.",
                    simpleTerms = "Measure it at the factory gate (Output), in people's paychecks (Income), or at the cash register (Expenditure).",
                    practicalExample = "To avoid double counting bread: do NOT add ₹10 (wheat) + ₹15 (flour) + ₹25 (bread) = ₹50. Count ONLY final bread ₹25 OR sum Value Added: 10 + 5 + 10 = ₹25!",
                    keyPoints = listOf(
                        "Output Method precaution: Avoid Double Counting; deduct indirect taxes & add subsidies for factor cost.",
                        "Income Method precaution: Exclude transfer payments (gifts, pensions, unemployment doles) and illegal/windfall gains.",
                        "Expenditure Method precaution: Exclude intermediate spending and second-hand goods."
                    )
                ),
                ConceptSection(
                    id = "c8_sec3",
                    title = "Difficulties in Measuring National Income",
                    explanation = "Estimating NI accurately in developing countries like India faces both Conceptual/Theoretical difficulties (transfer payments, unpaid services like homemakers' care, illegal black-market income, self-consumed farm produce, valuation of government services, changing price levels) and Practical/Statistical difficulties (double counting, non-monetized barter sector, inadequate & unreliable data, depreciation estimation problems, illiteracy, lack of occupational specialization).",
                    simpleTerms = "It is hard to count income accurately when some work is unpaid, some cash goes unrecorded, and small villages still trade without receipts.",
                    practicalExample = "A farmer keeping 40% of his wheat harvest for his own family creates real output that never passes through a market sale.",
                    keyPoints = listOf(
                        "Theoretical (Conceptual): Transfer payments, unpaid services, illegal income, self-consumption, changing prices.",
                        "Practical (Statistical): Double counting, non-monetized sector, poor data, illiteracy, depreciation disputes."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_8_ni",
                    chapterId = 8,
                    term = "National Income",
                    definition = "The net value of all final goods and services produced by a country's residents during a given financial year, measured in monetary terms without double counting.",
                    simpleMeaning = "Country's total yearly value of final goods and services minus depreciation.",
                    keywords = listOf("final goods", "financial year", "money value", "no double counting")
                ),
                DefinitionItem(
                    id = "def_8_gdp",
                    chapterId = 8,
                    term = "Gross Domestic Product (GDP)",
                    definition = "The gross market value of all final goods and services produced within the domestic territory of a country during a year, inclusive of depreciation.",
                    simpleMeaning = "Everything newly produced inside a country's borders in one year.",
                    keywords = listOf("domestic territory", "gross market value", "final goods")
                ),
                DefinitionItem(
                    id = "def_8_double_count",
                    chapterId = 8,
                    term = "Double Counting",
                    definition = "The error of counting the value of an intermediate good more than once while estimating national income, leading to an inflated total.",
                    simpleMeaning = "Mistakenly counting wheat, flour, AND bread separately.",
                    keywords = listOf("intermediate good", "counted twice", "overestimation")
                ),
                DefinitionItem(
                    id = "def_8_transfer",
                    chapterId = 8,
                    term = "Transfer Payments",
                    definition = "One-way payments made without receiving any productive good or service in return (e.g., old-age pensions, scholarships, gifts, donations). Excluded from National Income.",
                    simpleMeaning = "Free/unearned cash transfers not linked to current production.",
                    keywords = listOf("no service in return", "pensions", "excluded from NI")
                )
            ),
            features = listOf(
                PointItem("Macroeconomic Concept", "Measures income of the entire nation, not a single household."),
                PointItem("Value of Final Goods Only", "Excludes intermediate raw materials to prevent double counting."),
                PointItem("Net Aggregate Value", "Includes net income from abroad and excludes depreciation."),
                PointItem("Flow Concept", "Measured over one financial year (1st April to 31st March in India)."),
                PointItem("Money Value", "Expressed in currency (₹) so diverse goods can be summed together.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_8_gdp_gnp",
                    chapterId = 8,
                    title = "GDP vs GNP",
                    leftHeader = "Gross Domestic Product (GDP)",
                    rightHeader = "Gross National Product (GNP)",
                    rows = listOf(
                        Triple("Focus", "Territorial (inside country's borders).", "Citizenship/Residency (nationals anywhere)."),
                        Triple("Foreign Factor Income", "Excludes Net Factor Income from Abroad.", "Includes Net Factor Income from Abroad (R − P)."),
                        Triple("Formula", "C + I + G + (X − M)", "GDP + (R − P)")
                    )
                ),
                DifferenceItem(
                    id = "diff_8_gross_net",
                    chapterId = 8,
                    title = "Gross Domestic Product (GDP) vs Net Domestic Product (NDP)",
                    leftHeader = "GDP",
                    rightHeader = "NDP",
                    rows = listOf(
                        Triple("Depreciation", "Includes depreciation (wear & tear).", "Excludes depreciation."),
                        Triple("Formula", "NDP + Depreciation", "GDP − Depreciation")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_8_value_added",
                    title = "Value Added Method: Avoiding Double Counting",
                    caption = "Counting wheat, flour, and bread separately inflates NI to ₹50 instead of true ₹25",
                    headers = listOf("Stage", "Output Value (₹)", "Intermediate Cost (₹)", "Value Added (₹)"),
                    rows = listOf(
                        listOf("Farmer (Wheat)", "10", "0", "10"),
                        listOf("Miller (Flour)", "15", "10", "5"),
                        listOf("Baker (Bread)", "25", "15", "10"),
                        listOf("TOTAL (Correct NI)", "50 (WRONG!)", "25", "25 (CORRECT!)")
                    )
                )
            ),
            formulas = listOf(
                EconomicFormula(
                    id = "form_8_ni",
                    chapterId = 8,
                    title = "National Income Aggregate Identities",
                    expression = "GDP = C + I + G + (X − M)\nGNP = GDP + (R − P)\nNDP = GDP − D\nNNP = GNP − D",
                    symbols = listOf("C = Private Consumption", "I = Investment", "G = Govt Spending", "X−M = Net Exports", "R−P = Net Factor Income from Abroad", "D = Depreciation"),
                    whenToUse = "Convert between Domestic↔National using (R−P), and Gross↔Net using D.",
                    commonMistake = "Always subtract Depreciation (D) when moving from Gross to Net."
                )
            ),
            summaryPoints = listOf(
                "National Income tracks net final output produced in one financial year (April 1 – March 31).",
                "Domestic → National: add Net Factor Income from Abroad (R − P).",
                "Gross → Net: subtract Depreciation (D).",
                "Three methods: Output (Final/Value Added), Income (Rent+Wages+Interest+Profit+Mixed Income), Expenditure (C+I+G+X−M).",
                "Always exclude transfer payments, second-hand goods, illegal gains, and intermediate products."
            ),
            keyTerms = listOf("GDP", "GNP", "NDP", "NNP", "Depreciation", "Double Counting", "Value Added", "Transfer Payments", "Circular Flow", "Financial Year"),
            lastMinuteTips = listOf(
                "Draw the 2-sector Circular Flow diagram neatly with TWO arrows: Real Flow (goods & factors) and Money Flow (payments & income).",
                "In Board answers on Difficulties, always separate headings into 'A. Theoretical Difficulties' and 'B. Practical Difficulties'."
            )
        )
    )
}
