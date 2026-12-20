package com.example.data.content

import com.example.data.model.NumericalPracticeItem
import com.example.data.model.NumericalProblem

object NumericalBank {
    val allNumericals: List<NumericalProblem> = listOf(
        // 1. Utility Calculations
        NumericalProblem(
            id = "num_utility_mu",
            chapterId = 2,
            category = "Utility",
            title = "Calculate Marginal Utility (MU) & Total Utility (TU)",
            formula = "MUₙ = TUₙ − TUₙ₋₁    |    TUₙ = Σ MU",
            symbols = listOf(
                "TUₙ = Total Utility from consuming n units",
                "TUₙ₋₁ = Total Utility from consuming (n − 1) units",
                "MUₙ = Marginal Utility added by the n-th unit",
                "Σ MU = Sum of all marginal utilities up to unit n"
            ),
            whenToUse = "Use when a table provides TU values and asks for MU, or provides MU values and asks to complete TU and identify the Point of Satiety.",
            solvedPrompt = "Given TU for units 1 to 6 as 10, 18, 24, 28, 30, 30, 28 (for 7th unit), find MU for each unit and identify the point of satiety.",
            givenData = listOf(
                "Units (X): 1, 2, 3, 4, 5, 6, 7",
                "TU (utils): 10, 18, 24, 28, 30, 30, 28"
            ),
            calculationSteps = listOf(
                "Unit 1: MU₁ = TU₁ − 0 = 10 − 0 = 10 utils",
                "Unit 2: MU₂ = 18 − 10 = 8 utils",
                "Unit 3: MU₃ = 24 − 18 = 6 utils",
                "Unit 4: MU₄ = 28 − 24 = 4 utils",
                "Unit 5: MU₅ = 30 − 28 = 2 utils",
                "Unit 6: MU₆ = 30 − 30 = 0 utils (Point of Satiety)",
                "Unit 7: MU₇ = 28 − 30 = −2 utils (Disutility)"
            ),
            finalAnswer = "MU sequence: 10, 8, 6, 4, 2, 0, −2. Point of Satiety is at the 6th unit where TU is maximum (30) and MU = 0.",
            commonMistake = "Students often forget that MU for the 1st unit equals TU₁ (not zero), and miss the negative sign when TU starts declining.",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "If MU values for 5 units are 12, 9, 6, 3, 0, find TU for each unit.",
                    solutionSteps = listOf(
                        "TU₁ = 12",
                        "TU₂ = 12 + 9 = 21",
                        "TU₃ = 21 + 6 = 27",
                        "TU₄ = 27 + 3 = 30",
                        "TU₅ = 30 + 0 = 30 (Maximum TU / Satiety)"
                    ),
                    answer = "TU = 12, 21, 27, 30, 30 utils."
                ),
                NumericalPracticeItem(
                    question = "A consumer gets TU = 45 from 4 mangoes and TU = 50 from 5 mangoes. Find MU of the 5th mango.",
                    solutionSteps = listOf(
                        "MU₅ = TU₅ − TU₄",
                        "MU₅ = 50 − 45 = 5 utils"
                    ),
                    answer = "MU of the 5th mango = 5 utils."
                )
            )
        ),

        // 2. Price Elasticity — Percentage Method
        NumericalProblem(
            id = "num_ed_percentage",
            chapterId = 4,
            category = "Elasticity",
            title = "Price Elasticity of Demand (Percentage Method)",
            formula = "Ed = (%ΔQ / %ΔP) = (ΔQ / ΔP) × (P / Q)",
            symbols = listOf(
                "Ed = Price Elasticity of Demand (absolute value)",
                "ΔQ = Q₁ − Q (Change in quantity demanded)",
                "ΔP = P₁ − P (Change in price)",
                "P = Original price, Q = Original quantity"
            ),
            whenToUse = "Use when original and new prices and quantities are given, or when percentage changes in price and quantity are directly stated.",
            solvedPrompt = "When price of a commodity rises from ₹20 to ₹25 per kg, its demand falls from 100 kg to 80 kg. Calculate Ed and state the type of elasticity.",
            givenData = listOf(
                "Original Price (P) = ₹20",
                "New Price (P₁) = ₹25  ⇒  ΔP = 25 − 20 = +₹5",
                "Original Quantity (Q) = 100 kg",
                "New Quantity (Q₁) = 80 kg  ⇒  ΔQ = 80 − 100 = −20 kg"
            ),
            calculationSteps = listOf(
                "%ΔQ = (−20 / 100) × 100 = −20%",
                "%ΔP = (5 / 20) × 100 = +25%",
                "Ed = (%ΔQ / %ΔP) = (−20%) / (+25%) = −0.8",
                "Ignoring the negative sign (which only reflects the inverse law of demand): |Ed| = 0.8",
                "Cross-check: (ΔQ/ΔP) × (P/Q) = (−20/5) × (20/100) = −4 × 0.2 = −0.8"
            ),
            finalAnswer = "Ed = 0.8 (< 1). Demand is Relatively Inelastic.",
            commonMistake = "Dividing by the new price (P₁) or new quantity (Q₁) instead of the original values P and Q.",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "Price falls by 10% and quantity demanded rises by 25%. Find Ed and classify it.",
                    solutionSteps = listOf(
                        "Ed = %ΔQ / %ΔP = 25% / (−10%) = −2.5",
                        "|Ed| = 2.5"
                    ),
                    answer = "Ed = 2.5 (> 1). Demand is Relatively Elastic."
                ),
                NumericalPracticeItem(
                    question = "Price changes from ₹10 to ₹12, demand falls from 50 units to 40 units. Calculate Ed.",
                    solutionSteps = listOf(
                        "ΔP = 12 − 10 = 2, ΔQ = 40 − 50 = −10",
                        "Ed = (ΔQ / ΔP) × (P / Q) = (−10 / 2) × (10 / 50)",
                        "Ed = −5 × 0.2 = −1.0  ⇒  |Ed| = 1"
                    ),
                    answer = "Ed = 1 (Unitary Elastic Demand)."
                )
            )
        ),

        // 3. Geometric / Point Elasticity
        NumericalProblem(
            id = "num_ed_geometric",
            chapterId = 4,
            category = "Elasticity",
            title = "Point Elasticity of Demand (Geometric Method)",
            formula = "Ed = Lower Segment of Demand Curve / Upper Segment of Demand Curve",
            symbols = listOf(
                "Lower Segment = Distance from the given point to the X-axis intercept (PB)",
                "Upper Segment = Distance from the given point to the Y-axis intercept (PA)"
            ),
            whenToUse = "Use when a straight-line demand curve length (e.g., 8 cm or 10 cm) and a point position are given.",
            solvedPrompt = "A linear demand curve AB measures 8 cm. Find Ed at point P located 2 cm below A, midpoint M (4 cm), and point R located 6 cm below A.",
            givenData = listOf(
                "Total length AB = 8 cm"
            ),
            calculationSteps = listOf(
                "At point P (2 cm from A): Upper PA = 2 cm, Lower PB = 6 cm → Ed = 6 / 2 = 3 (> 1, Relatively Elastic)",
                "At midpoint M (4 cm from A): Upper MA = 4 cm, Lower MB = 4 cm → Ed = 4 / 4 = 1 (Unitary Elastic)",
                "At point R (6 cm from A): Upper RA = 6 cm, Lower RB = 2 cm → Ed = 2 / 6 = 0.33 (< 1, Relatively Inelastic)"
            ),
            finalAnswer = "At P: Ed = 3 | At M: Ed = 1 | At R: Ed = 0.33.",
            commonMistake = "Reversing the fraction as Upper / Lower instead of Lower / Upper.",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "If linear demand curve AB = 12 cm, calculate Ed at a point 3 cm from B.",
                    solutionSteps = listOf(
                        "Lower segment = 3 cm",
                        "Upper segment = 12 − 3 = 9 cm",
                        "Ed = Lower / Upper = 3 / 9 = 0.33"
                    ),
                    answer = "Ed = 0.33 (Relatively Inelastic)."
                )
            )
        ),

        // 4. Total Expenditure (Outlay) Method
        NumericalProblem(
            id = "num_ed_outlay",
            chapterId = 4,
            category = "Elasticity",
            title = "Total Expenditure (Outlay) Method",
            formula = "TE = P × Q",
            symbols = listOf(
                "TE = Total Expenditure (Total Outlay)",
                "P = Price per unit",
                "Q = Quantity demanded"
            ),
            whenToUse = "Use when asked to classify elasticity as Ed > 1, Ed = 1, or Ed < 1 by comparing total spending before and after a price change.",
            solvedPrompt = "Classify elasticity: (a) P falls ₹10→₹8, Q rises 20→30. (b) P rises ₹10→₹12, Q falls 20→18. (c) P falls ₹10→₹5, Q rises 10→20.",
            givenData = listOf(
                "Rule: Opposite direction of P & TE ⇒ Ed > 1",
                "Rule: TE unchanged ⇒ Ed = 1",
                "Rule: Same direction of P & TE ⇒ Ed < 1"
            ),
            calculationSteps = listOf(
                "(a) Old TE = 10 × 20 = ₹200. New TE = 8 × 30 = ₹240. Price fell, TE rose (opposite) ⇒ Ed > 1.",
                "(b) Old TE = 10 × 20 = ₹200. New TE = 12 × 18 = ₹216. Price rose, TE rose (same) ⇒ Ed < 1.",
                "(c) Old TE = 10 × 10 = ₹100. New TE = 5 × 20 = ₹100. Price fell, TE unchanged ⇒ Ed = 1."
            ),
            finalAnswer = "(a) Relatively Elastic (Ed > 1), (b) Relatively Inelastic (Ed < 1), (c) Unitary Elastic (Ed = 1).",
            commonMistake = "Confusing the rule for Total Expenditure with price–quantity movement: always compare Price (P) against Total Expenditure (TE).",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "Price rises from ₹5 to ₹6 and quantity falls from 100 to 80 units. Determine elasticity by outlay method.",
                    solutionSteps = listOf(
                        "Old TE = 5 × 100 = ₹500",
                        "New TE = 6 × 80 = ₹480",
                        "P rises, TE falls (opposite direction)"
                    ),
                    answer = "Relatively Elastic Demand (Ed > 1)."
                )
            )
        ),

        // 5. Simple Price Index Number
        NumericalProblem(
            id = "num_index_price",
            chapterId = 7,
            category = "Index Numbers",
            title = "Price Index Number (Simple Aggregate Method)",
            formula = "P₀₁ = (Σp₁ / Σp₀) × 100",
            symbols = listOf(
                "P₀₁ = Price Index Number for current year relative to base year",
                "Σp₁ = Sum of prices in the current year",
                "Σp₀ = Sum of prices in the base year"
            ),
            whenToUse = "Use when given unweighted prices of a basket of commodities in both a base year (p₀) and a current year (p₁).",
            solvedPrompt = "Commodities A, B, C, D have base year (2015) prices ₹20, ₹60, ₹100, ₹20 and current year (2024) prices ₹30, ₹75, ₹125, ₹20. Calculate P₀₁.",
            givenData = listOf(
                "Base year prices (p₀): 20, 60, 100, 20",
                "Current year prices (p₁): 30, 75, 125, 20"
            ),
            calculationSteps = listOf(
                "Σp₀ = 20 + 60 + 100 + 20 = 200",
                "Σp₁ = 30 + 75 + 125 + 20 = 250",
                "P₀₁ = (250 / 200) × 100",
                "P₀₁ = 1.25 × 100 = 125"
            ),
            finalAnswer = "P₀₁ = 125 (indicates a 25% rise in the general price level since the base year).",
            commonMistake = "Putting base year sum Σp₀ in the numerator instead of current year sum Σp₁.",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "If Σp₀ = 400 and Σp₁ = 460, calculate the Price Index Number and interpret it.",
                    solutionSteps = listOf(
                        "P₀₁ = (Σp₁ / Σp₀) × 100",
                        "P₀₁ = (460 / 400) × 100 = 115"
                    ),
                    answer = "P₀₁ = 115 (15% price increase)."
                )
            )
        ),

        // 6. Quantity & Value Index Numbers
        NumericalProblem(
            id = "num_index_qty_val",
            chapterId = 7,
            category = "Index Numbers",
            title = "Quantity Index & Value Index Numbers",
            formula = "Q₀₁ = (Σq₁ / Σq₀) × 100    |    V₀₁ = (Σp₁q₁ / Σp₀q₀) × 100",
            symbols = listOf(
                "Σq₁ = Sum of current year quantities",
                "Σq₀ = Sum of base year quantities",
                "Σp₁q₁ = Total value in current year",
                "Σp₀q₀ = Total value in base year"
            ),
            whenToUse = "Use Q₀₁ to measure changes in physical volume of output/trade, and V₀₁ to measure changes in total monetary value (Price × Quantity).",
            solvedPrompt = "Commodity X: p₀=10, q₀=5, p₁=12, q₁=6. Commodity Y: p₀=20, q₀=4, p₁=25, q₁=5. Find Q₀₁ and V₀₁.",
            givenData = listOf(
                "X: p₀q₀ = 10×5 = 50;  p₁q₁ = 12×6 = 72",
                "Y: p₀q₀ = 20×4 = 80;  p₁q₁ = 25×5 = 125"
            ),
            calculationSteps = listOf(
                "Σq₀ = 5 + 4 = 9;  Σq₁ = 6 + 5 = 11",
                "Q₀₁ = (11 / 9) × 100 = 122.22",
                "Σp₀q₀ = 50 + 80 = 130;  Σp₁q₁ = 72 + 125 = 197",
                "V₀₁ = (197 / 130) × 100 = 151.54"
            ),
            finalAnswer = "Quantity Index Q₀₁ = 122.22  |  Value Index V₀₁ = 151.54.",
            commonMistake = "Multiplying (Σp₁ × Σq₁) instead of computing p₁q₁ separately for each commodity and then summing.",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "If Σp₀q₀ = 250 and Σp₁q₁ = 325, compute Value Index V₀₁.",
                    solutionSteps = listOf(
                        "V₀₁ = (325 / 250) × 100 = 130"
                    ),
                    answer = "V₀₁ = 130 (30% increase in total value)."
                )
            )
        ),

        // 7. Laspeyres & Paasche Index Numbers
        NumericalProblem(
            id = "num_index_laspeyres_paasche",
            chapterId = 7,
            category = "Index Numbers",
            title = "Weighted Index: Laspeyres & Paasche Methods",
            formula = "Laspeyres: P₀₁(L) = (Σp₁q₀ / Σp₀q₀) × 100    |    Paasche: P₀₁(P) = (Σp₁q₁ / Σp₀q₁) × 100",
            symbols = listOf(
                "q₀ = Base year quantity (weight in Laspeyres)",
                "q₁ = Current year quantity (weight in Paasche)",
                "p₀ = Base year price, p₁ = Current year price"
            ),
            whenToUse = "Use when quantities differ between base and current years and weighted price index numbers are asked in Board examinations.",
            solvedPrompt = "Item A: p₀=2, q₀=10, p₁=4, q₁=8. Item B: p₀=5, q₀=6, p₁=6, q₁=10. Calculate Laspeyres and Paasche Index Numbers.",
            givenData = listOf(
                "A: p₁q₀=40, p₀q₀=20, p₁q₁=32, p₀q₁=16",
                "B: p₁q₀=36, p₀q₀=30, p₁q₁=60, p₀q₁=50"
            ),
            calculationSteps = listOf(
                "Σp₁q₀ = 40 + 36 = 76;  Σp₀q₀ = 20 + 30 = 50",
                "Laspeyres P₀₁(L) = (76 / 50) × 100 = 152",
                "Σp₁q₁ = 32 + 60 = 92;  Σp₀q₁ = 16 + 50 = 66",
                "Paasche P₀₁(P) = (92 / 66) × 100 = 139.39"
            ),
            finalAnswer = "Laspeyres = 152.00  |  Paasche = 139.39.",
            commonMistake = "Mixing q₀ and q₁ weights: remember Laspeyres uses BASE (q₀) and Paasche uses CURRENT (q₁).",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "Given Σp₁q₀ = 620, Σp₀q₀ = 500, Σp₁q₁ = 750, Σp₀q₁ = 600. Find Laspeyres and Paasche indices.",
                    solutionSteps = listOf(
                        "P₀₁(L) = (620 / 500) × 100 = 124",
                        "P₀₁(P) = (750 / 600) × 100 = 125"
                    ),
                    answer = "Laspeyres = 124  |  Paasche = 125."
                )
            )
        ),

        // 8. National Income Aggregates
        NumericalProblem(
            id = "num_ni_expenditure",
            chapterId = 8,
            category = "National Income",
            title = "GDP, GNP, NDP & NNP (Expenditure Method)",
            formula = "GDP = C + I + G + (X − M)\nGNP = GDP + (R − P)\nNDP = GDP − D\nNNP = GNP − D",
            symbols = listOf(
                "C = Private Final Consumption Expenditure",
                "I = Gross Domestic Investment",
                "G = Government Final Consumption Expenditure",
                "(X − M) = Net Exports (Exports minus Imports)",
                "(R − P) = Net Factor Income from Abroad (Receipts minus Payments)",
                "D = Depreciation (Consumption of Fixed Capital)"
            ),
            whenToUse = "Use when final spending components, net exports, net income from abroad, and depreciation are given.",
            solvedPrompt = "In ₹ crores: C = 4,000; I = 1,200; G = 1,500; X = 600; M = 400; R = 300; P = 150; Depreciation (D) = 500. Calculate GDP, GNP, NDP, and NNP.",
            givenData = listOf(
                "C = 4,000 | I = 1,200 | G = 1,500",
                "X − M = 600 − 400 = +200",
                "R − P = 300 − 150 = +150",
                "Depreciation (D) = 500"
            ),
            calculationSteps = listOf(
                "GDP = C + I + G + (X − M) = 4,000 + 1,200 + 1,500 + 200 = ₹6,900 crore",
                "GNP = GDP + (R − P) = 6,900 + 150 = ₹7,050 crore",
                "NDP = GDP − D = 6,900 − 500 = ₹6,400 crore",
                "NNP = GNP − D = 7,050 − 500 = ₹6,550 crore"
            ),
            finalAnswer = "GDP = ₹6,900 cr | GNP = ₹7,050 cr | NDP = ₹6,400 cr | NNP = ₹6,550 cr.",
            commonMistake = "Adding Depreciation instead of subtracting it when converting Gross (G) to Net (N).",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "If GDP = ₹8,000 cr, Receipts from abroad R = ₹200 cr, Payments abroad P = ₹350 cr, Depreciation = ₹400 cr, find GNP and NNP.",
                    solutionSteps = listOf(
                        "Net Factor Income (R − P) = 200 − 350 = −₹150 cr",
                        "GNP = 8,000 + (−150) = ₹7,850 cr",
                        "NNP = 7,850 − 400 = ₹7,450 cr"
                    ),
                    answer = "GNP = ₹7,850 cr | NNP = ₹7,450 cr."
                )
            )
        ),

        // 9. Supply Elasticity
        NumericalProblem(
            id = "num_es_supply",
            chapterId = 5,
            category = "Supply",
            title = "Price Elasticity of Supply (Es)",
            formula = "Es = (%ΔQs / %ΔP) = (ΔQ / ΔP) × (P / Q)",
            symbols = listOf(
                "Es = Price Elasticity of Supply (positive sign)",
                "ΔQ = Q₁ − Q (Change in quantity supplied)",
                "ΔP = P₁ − P (Change in price)"
            ),
            whenToUse = "Use when calculating responsiveness of quantity supplied by producers to a change in price.",
            solvedPrompt = "When price rises from ₹40 to ₹50 per unit, supply expands from 200 to 300 units. Find Es.",
            givenData = listOf(
                "P = 40, P₁ = 50 ⇒ ΔP = +10",
                "Q = 200, Q₁ = 300 ⇒ ΔQ = +100"
            ),
            calculationSteps = listOf(
                "Es = (ΔQ / ΔP) × (P / Q)",
                "Es = (100 / 10) × (40 / 200)",
                "Es = 10 × 0.2 = 2.0"
            ),
            finalAnswer = "Es = 2.0 (> 1). Supply is Relatively Elastic.",
            commonMistake = "Adding a minus sign—remember supply has a DIRECT relationship with price, so Es is always positive.",
            practiceItems = listOf(
                NumericalPracticeItem(
                    question = "Price rises by 20% and quantity supplied increases by 10%. Find Es.",
                    solutionSteps = listOf(
                        "Es = %ΔQs / %ΔP = 10% / 20% = 0.5"
                    ),
                    answer = "Es = 0.5 (< 1, Relatively Inelastic Supply)."
                )
            )
        )
    )
}
