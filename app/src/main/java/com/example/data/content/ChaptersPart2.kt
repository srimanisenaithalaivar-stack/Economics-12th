package com.example.data.content

import com.example.data.model.ChapterModule
import com.example.data.model.ConceptSection
import com.example.data.model.DataSchedule
import com.example.data.model.DefinitionItem
import com.example.data.model.DifferenceItem
import com.example.data.model.EconomicFormula
import com.example.data.model.EconomicLaw
import com.example.data.model.PointItem

object ChaptersPart2 {
    val chapters: List<ChapterModule> = listOf(
        // ============================================================
        // MODULE 4: ELASTICITY OF DEMAND
        // ============================================================
        ChapterModule(
            id = 4,
            numberLabel = "CH 04",
            title = "Elasticity of Demand",
            shortTitle = "Elasticity",
            category = "Microeconomics",
            estimatedMinutes = 35,
            introWhatItTeaches = "While the Law of Demand only tells us the DIRECTION of change (price down → demand up), Elasticity of Demand measures the MAGNITUDE (HOW MUCH demand changes!). It covers Price, Income, and Cross Elasticity, five types of Price Elasticity, three measurement methods, and real-world applications.",
            introWhyItMatters = "This is a prime scoring chapter containing BOTH guaranteed-style conceptual diagrams (5 types + geometric method) AND numerical calculations (Percentage, Outlay, and Geometric methods). Every formula here must be memorized accurately.",
            coreConceptsList = listOf(
                "3 Concepts: Income Elasticity (Ey), Cross Elasticity (Ec), Price Elasticity (Ed)",
                "5 Types of Price Elasticity: Ed = 0, Ed = ∞, Ed = 1, Ed > 1, Ed < 1",
                "3 Measurement Methods: Ratio/Percentage, Total Expenditure (Outlay), Point/Geometric",
                "Factors Influencing Price Elasticity of Demand",
                "Practical Importance for Producers, Government, Taxation & International Trade"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c4_sec1",
                    title = "Three Concepts of Elasticity of Demand",
                    explanation = "Demand responds to three major quantifiable variables: (1) Price Elasticity (Ed) measures responsiveness of quantity demanded to a change in the commodity's own price; (2) Income Elasticity (Ey) measures responsiveness to a change in consumer income (positive for normal goods, negative for inferior goods); (3) Cross Elasticity (Ec) measures responsiveness of demand for commodity A to a change in the price of related commodity B (positive for substitutes like tea/coffee, negative for complements like car/petrol).",
                    simpleTerms = "Elasticity means 'stretchiness'. If sales stretch sharply when price or income shifts slightly, demand is elastic. If sales barely budge, demand is inelastic.",
                    practicalExample = "Salt has almost zero stretch (inelastic) — even if price doubles, families buy nearly the same packet. Airline vacation tickets stretch sharply during discounts (elastic).",
                    keyPoints = listOf(
                        "Price Elasticity (Ed) = %ΔQ / %ΔP.",
                        "Income Elasticity (Ey) = %ΔQ / %ΔY.",
                        "Cross Elasticity (Ec) = %ΔQₐ / %ΔPᵦ."
                    )
                ),
                ConceptSection(
                    id = "c4_sec2",
                    title = "Five Types of Price Elasticity of Demand",
                    explanation = "Depending on how strongly quantity reacts to price, Price Elasticity takes five exact values: (1) Perfectly Elastic (Ed = ∞): tiny price rise drops demand to zero; horizontal line. (2) Perfectly Inelastic (Ed = 0): price change produces zero change in demand (e.g., salt, life-saving drugs); vertical line. (3) Unitary Elastic (Ed = 1): percentage change in demand equals percentage change in price; rectangular hyperbola curve. (4) Relatively Elastic (Ed > 1): % change in demand exceeds % change in price (luxuries); flatter curve. (5) Relatively Inelastic (Ed < 1): % change in demand is smaller than % change in price (necessities); steeper curve.",
                    simpleTerms = "Memorize the shapes: Vertical = 0, Horizontal = ∞, Steep = <1 (needs), Flat = >1 (wants/luxuries), Smooth arch = 1.",
                    practicalExample = "Insulin for a diabetic patient (Ed ≈ 0, vertical). Gold jewellery or luxury holidays (Ed > 1, flatter curve).",
                    keyPoints = listOf(
                        "Ed = ∞ → Horizontal line parallel to X-axis.",
                        "Ed = 0 → Vertical line parallel to Y-axis.",
                        "Ed = 1 → Rectangular hyperbola.",
                        "Ed > 1 → Flatter downward slope.",
                        "Ed < 1 → Steeper downward slope."
                    )
                ),
                ConceptSection(
                    id = "c4_sec3",
                    title = "Three Methods to Measure Price Elasticity",
                    explanation = "Alfred Marshall provided three practical methods: (1) Ratio or Percentage Method: Ed = (%ΔQ/%ΔP) = (ΔQ/ΔP) × (P/Q). (2) Total Expenditure (Outlay) Method: compare Total Spending (P × Q) before and after a price change — opposite direction means Ed > 1, unchanged means Ed = 1, same direction means Ed < 1. (3) Point or Geometric Method: on a straight-line demand curve AB, Ed at any point = Lower Segment / Upper Segment.",
                    simpleTerms = "Use Percentage when exact numbers are given, Outlay when comparing total revenue bills, and Geometric when reading points on a straight-line graph.",
                    practicalExample = "If a ticket price drops from ₹500 to ₹400 and total box office collection rises from ₹50,000 to ₹60,000 (opposite direction), demand is Relatively Elastic (Ed > 1).",
                    keyPoints = listOf(
                        "Outlay Method never gives the exact numeric value—only whether Ed > 1, = 1, or < 1.",
                        "Geometric Method on linear AB: Midpoint = 1, Upper half > 1, Lower half < 1, Y-intercept = ∞, X-intercept = 0."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_4_ed",
                    chapterId = 4,
                    term = "Price Elasticity of Demand",
                    definition = "The ratio of proportionate (percentage) change in quantity demanded of a commodity to a given proportionate (percentage) change in its own price.",
                    simpleMeaning = "How strongly quantity demanded reacts to a price change.",
                    keywords = listOf("proportionate change", "quantity demanded", "own price", "ratio")
                ),
                DefinitionItem(
                    id = "def_4_ey",
                    chapterId = 4,
                    term = "Income Elasticity of Demand",
                    definition = "The ratio of percentage change in quantity demanded of a commodity to a percentage change in the income of the consumer.",
                    simpleMeaning = "How much your buying changes when your salary rises or falls.",
                    keywords = listOf("consumer income", "normal goods", "inferior goods")
                ),
                DefinitionItem(
                    id = "def_4_ec",
                    chapterId = 4,
                    term = "Cross Elasticity of Demand",
                    definition = "The percentage change in quantity demanded of one commodity (A) due to a percentage change in the price of a related commodity (B).",
                    simpleMeaning = "How tea demand changes when coffee price changes.",
                    keywords = listOf("related commodity", "substitutes", "complementary")
                )
            ),
            features = listOf(
                PointItem("Nature of Commodity", "Necessities (milk, salt) are inelastic; luxuries (AC, cars) are elastic."),
                PointItem("Availability of Substitutes", "More close substitutes = more elastic demand (e.g., soaps, soft drinks)."),
                PointItem("Proportion of Income Spent", "Tiny-share items (matchbox, pin) are inelastic; big-share items (appliances) are elastic."),
                PointItem("Number of Uses", "Multi-use goods (electricity) are more elastic than single-use goods."),
                PointItem("Habits & Urgency", "Habitual goods (tea, tobacco) and urgent medical care have inelastic demand."),
                PointItem("Time Period", "Longer the time period, more elastic the demand as consumers adjust and find substitutes."),
                PointItem("Durability", "Durable goods (furniture, phones) are relatively elastic since purchases can be postponed.")
            ),
            advantages = listOf(
                PointItem("Importance to Producer / Monopolist", "Helps decide pricing: charge higher price where demand is inelastic, lower price where elastic."),
                PointItem("Importance to Government", "Finance Minister taxes inelastic goods (tobacco, fuel) heavily to raise predictable revenue."),
                PointItem("Factor Pricing", "Trade unions demand higher wages successfully when the product's demand is inelastic."),
                PointItem("Foreign Trade & Terms of Trade", "Guides countries in setting export prices and deciding currency devaluation impacts.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_4_elastic_inelastic",
                    chapterId = 4,
                    title = "Relatively Elastic (Ed > 1) vs Relatively Inelastic (Ed < 1)",
                    leftHeader = "Relatively Elastic (Ed > 1)",
                    rightHeader = "Relatively Inelastic (Ed < 1)",
                    rows = listOf(
                        Triple("Response", "%ΔQ is greater than %ΔP.", "%ΔQ is smaller than %ΔP."),
                        Triple("Curve Shape", "Flatter downward sloping curve.", "Steeper downward sloping curve."),
                        Triple("Goods Type", "Luxuries and comforts with substitutes.", "Necessities and habitual goods."),
                        Triple("Total Outlay", "Price & Total Expenditure move oppositely.", "Price & Total Expenditure move in same direction.")
                    )
                ),
                DifferenceItem(
                    id = "diff_4_perf_e_i",
                    chapterId = 4,
                    title = "Perfectly Elastic (Ed = ∞) vs Perfectly Inelastic (Ed = 0)",
                    leftHeader = "Perfectly Elastic (Ed = ∞)",
                    rightHeader = "Perfectly Inelastic (Ed = 0)",
                    rows = listOf(
                        Triple("Price Effect", "Slight price change causes infinite change in Qd.", "Any price change causes zero change in Qd."),
                        Triple("Curve Shape", "Horizontal line parallel to X-axis.", "Vertical line parallel to Y-axis."),
                        Triple("Reality", "Theoretical extreme (ideal competition).", "Near-real for salt, life-saving medicines.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_4_outlay",
                    title = "Total Expenditure (Outlay) Decision Table",
                    caption = "Compare direction of Price (P) vs Total Expenditure (TE = P × Q)",
                    headers = listOf("Price Change", "TE Change", "Elasticity Type", "Value"),
                    rows = listOf(
                        listOf("P ↓ (or ↑)", "TE ↑ (or ↓)", "Relatively Elastic", "Ed > 1"),
                        listOf("P ↓ or ↑", "TE Constant", "Unitary Elastic", "Ed = 1"),
                        listOf("P ↓ (or ↑)", "TE ↓ (or ↑)", "Relatively Inelastic", "Ed < 1")
                    )
                )
            ),
            formulas = listOf(
                EconomicFormula(
                    id = "form_4_ed",
                    chapterId = 4,
                    title = "Price Elasticity (Percentage Method)",
                    expression = "Ed = (%ΔQ / %ΔP) = (ΔQ / ΔP) × (P / Q)",
                    symbols = listOf("ΔQ = Q₁ − Q", "ΔP = P₁ − P", "P = original price", "Q = original quantity"),
                    whenToUse = "When original & new prices and quantities are given.",
                    commonMistake = "Always put original P and Q in the ratio, never the new values."
                ),
                EconomicFormula(
                    id = "form_4_geom",
                    chapterId = 4,
                    title = "Point / Geometric Method",
                    expression = "Ed = Lower Segment / Upper Segment",
                    symbols = listOf("Lower = distance to X-axis", "Upper = distance to Y-axis"),
                    whenToUse = "For measuring elasticity at specific points on a linear demand curve.",
                    commonMistake = "Never flip it to Upper / Lower."
                ),
                EconomicFormula(
                    id = "form_4_ey",
                    chapterId = 4,
                    title = "Income Elasticity & Cross Elasticity",
                    expression = "Ey = (ΔQ/ΔY) × (Y/Q)   |   Ec = (ΔQₐ/ΔPᵦ) × (Pᵦ/Qₐ)",
                    symbols = listOf("Y = consumer income", "Pᵦ = price of related good B"),
                    whenToUse = "When measuring response to income or price of substitutes/complements.",
                    commonMistake = "Sign matters here! Positive Ey = normal good; Negative Ey = inferior good."
                )
            ),
            summaryPoints = listOf(
                "Elasticity quantifies HOW MUCH demand changes when a determinant changes.",
                "Five values of Ed: 0 (vertical), <1 (steep), 1 (rectangular hyperbola), >1 (flat), ∞ (horizontal).",
                "Three measurement methods: Percentage/Ratio, Total Expenditure (Outlay), Point/Geometric.",
                "Key determinants: nature of good, substitutes, income share, habits, urgency, durability, time."
            ),
            keyTerms = listOf("Ed = ∞", "Ed = 0", "Rectangular Hyperbola", "Total Outlay", "Geometric Method", "Income Elasticity", "Cross Elasticity", "Substitutes"),
            lastMinuteTips = listOf(
                "In numerical answers, always write the formula FIRST, show substitution, ignore the minus sign for |Ed|, AND state the elasticity type in words (e.g., 'Relatively Inelastic').",
                "Remember: a steep curve = inelastic; a flat curve = elastic."
            )
        ),

        // ============================================================
        // MODULE 5: SUPPLY ANALYSIS
        // ============================================================
        ChapterModule(
            id = 5,
            numberLabel = "CH 05",
            title = "Supply Analysis",
            shortTitle = "Supply Analysis",
            category = "Microeconomics",
            estimatedMinutes = 28,
            introWhatItTeaches = "Supply Analysis examines the seller's side of the market. It sharply distinguishes Total Output, Stock, and Supply, explains determinants and the Law of Supply, covers the famous backward-bending labour supply exception, and introduces Cost and Revenue concepts.",
            introWhyItMatters = "Distinguishing Stock vs Supply and Output vs Supply is one of the most popular 2-mark board exam items. Cost/Revenue definitions (TC, AC, MC, TR, AR, MR) are also essential for Chapter 6 (Forms of Market).",
            coreConceptsList = listOf(
                "Total Output vs Stock vs Supply",
                "Determinants of Supply (Price, Technology, Input Cost, Weather, Taxes, Infrastructure)",
                "Law of Supply: Statement, Assumptions, Upward Curve & Exceptions",
                "Variations (Expansion/Contraction) vs Changes (Increase/Decrease) in Supply",
                "Cost Concepts: Fixed Cost (TFC), Variable Cost (TVC), Total Cost (TC), AC, MC",
                "Revenue Concepts: Total Revenue (TR), Average Revenue (AR), Marginal Revenue (MR)"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c5_sec1",
                    title = "Total Output vs Stock vs Supply",
                    explanation = "Total Output is the entire quantity produced by a firm during a given period. Stock is the total quantity held by a seller for potential sale at a given point of time (a static concept). Supply is ONLY that portion of stock which the seller is actually willing and able to offer for sale at a specific price during a specific period of time (a flow concept). Therefore, Supply can never exceed Stock (Supply ≤ Stock).",
                    simpleTerms = "If a farmer harvests 500 sacks (Output), keeps 400 sacks in his godown (Stock), and agrees to sell 150 sacks today at ₹2,000/sack (Supply).",
                    practicalExample = "For perishable goods like fresh fish or milk, Stock practically equals Supply because sellers cannot store them long.",
                    keyPoints = listOf(
                        "Output comes from production; Stock is stored source of supply.",
                        "Stock is a static concept (at a point in time); Supply is a flow concept (over a period of time).",
                        "Supply can be equal to or less than Stock, never greater than Stock."
                    )
                ),
                ConceptSection(
                    id = "c5_sec2",
                    title = "Cost Concepts: TC, AC and MC",
                    explanation = "Total Cost (TC) = Total Fixed Cost (TFC, e.g., factory rent, permanent salaries) + Total Variable Cost (TVC, e.g., raw materials, daily wages). Average Cost (AC) is cost per unit = TC / TQ. Marginal Cost (MC) is the extra cost incurred to produce one additional unit: MCₙ = TCₙ − TCₙ₋₁.",
                    simpleTerms = "TFC stays the same even if you bake 0 cakes. TVC grows as you buy more flour and sugar. MC asks 'How much extra did the 10th cake cost to make?'",
                    practicalExample = "If TC of 4 units is ₹400 and TC of 5 units is ₹480, then MC₅ = ₹80 and AC₅ = 480 / 5 = ₹96.",
                    keyPoints = listOf(
                        "TC = TFC + TVC.",
                        "AC = TC / TQ.",
                        "MCₙ = TCₙ − TCₙ₋₁."
                    )
                ),
                ConceptSection(
                    id = "c5_sec3",
                    title = "Revenue Concepts: TR, AR and MR",
                    explanation = "Total Revenue (TR) is total sales receipts = Price × Quantity sold. Average Revenue (AR) is revenue per unit = TR / TQ (which mathematically equals Price!). Marginal Revenue (MR) is the net addition to total revenue from selling one extra unit: MRₙ = TRₙ − TRₙ₋₁.",
                    simpleTerms = "If you sell 10 notebooks at ₹50 each: TR = ₹500, AR = ₹50, and selling the 11th notebook at ₹50 adds MR = ₹50.",
                    practicalExample = "AR = Price holds true across all markets—perfect competition and monopoly alike.",
                    keyPoints = listOf(
                        "TR = P × Q.",
                        "AR = TR / TQ = Price.",
                        "MRₙ = TRₙ − TRₙ₋₁."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_5_supply",
                    chapterId = 5,
                    term = "Supply",
                    definition = "The quantity of a commodity that a seller is willing and able to offer for sale at a particular price during a given period of time.",
                    simpleMeaning = "Part of stock actually offered for sale at a specific price and time.",
                    keywords = listOf("willing and able", "particular price", "period of time")
                ),
                DefinitionItem(
                    id = "def_5_stock",
                    chapterId = 5,
                    term = "Stock",
                    definition = "The total quantity of a commodity available with a seller for potential sale at a given point of time.",
                    simpleMeaning = "Total goods sitting in inventory waiting to be sold.",
                    keywords = listOf("total quantity", "potential sale", "point of time")
                ),
                DefinitionItem(
                    id = "def_5_mc",
                    chapterId = 5,
                    term = "Marginal Cost (MC)",
                    definition = "The net addition made to total cost by producing one more unit of output.",
                    simpleMeaning = "Extra production cost of the last unit made.",
                    keywords = listOf("net addition", "total cost", "one more unit")
                ),
                DefinitionItem(
                    id = "def_5_mr",
                    chapterId = 5,
                    term = "Marginal Revenue (MR)",
                    definition = "The net addition made to total revenue by selling one extra unit of output.",
                    simpleMeaning = "Extra sales income from the last unit sold.",
                    keywords = listOf("net addition", "total revenue", "extra unit")
                )
            ),
            features = listOf(
                PointItem("Price & Profit Driven", "Higher market prices generally incentivize sellers to expand output and sales."),
                PointItem("Technology Dependent", "Modern machines reduce production cost and shift supply rightward."),
                PointItem("Input Costs", "Higher wages, fuel, or raw material prices reduce profit and shrink supply."),
                PointItem("Taxes & Subsidies", "Heavy GST/excise raises costs (decreases supply); subsidies encourage production (increases supply)."),
                PointItem("Natural Conditions", "Favourable monsoon boosts farm supply; floods/droughts slash it."),
                PointItem("Transport & Infrastructure", "Better highways and cold storage cut wastage and raise market supply.")
            ),
            laws = listOf(
                EconomicLaw(
                    id = "law_supply",
                    chapterId = 5,
                    title = "Law of Supply",
                    statement = "Propounded by Prof. Alfred Marshall: 'Other things remaining constant, higher the price of a commodity, more is the quantity supplied and lower the price of a commodity, less is the quantity supplied.' Symbolically: Sx = f(Px).",
                    assumptions = listOf(
                        "Constant cost of production.",
                        "Constant technique of production.",
                        "No change in weather conditions.",
                        "No change in government taxation or subsidy policy.",
                        "No change in transport costs.",
                        "Prices of other goods remain constant.",
                        "No expectation of future price changes."
                    ),
                    explanation = "A producer aims to maximize profit. When market price rises while costs stay fixed, profit per unit expands—motivating sellers to release more stock and produce larger quantities. Thus, supply curve SS slopes upward from left to right.",
                    exceptions = listOf(
                        "Supply of Labour (Backward Bending Curve): Beyond a comfortable wage level, workers prefer extra leisure over extra work hours.",
                        "Agricultural Goods: Output depends on seasons and monsoons; farmers cannot immediately increase crop supply even if prices surge.",
                        "Urgent Need for Cash: Financially stressed sellers may sell MORE goods even when prices drop sharply.",
                        "Perishable Goods: Fish, fresh vegetables, and milk must be sold immediately regardless of falling prices.",
                        "Rare Goods: Historical paintings, antiques, and vintage coins have strictly fixed supply regardless of sky-high prices."
                    )
                )
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_5_stock_supply",
                    chapterId = 5,
                    title = "Stock vs Supply",
                    leftHeader = "Stock",
                    rightHeader = "Supply",
                    rows = listOf(
                        Triple("Meaning", "Total quantity available with the seller.", "Part of stock offered for sale at a given price."),
                        Triple("Concept Type", "Static (measured at a point of time).", "Flow (measured over a period of time)."),
                        Triple("Dependence", "Depends on production & storage.", "Depends on stock and market price."),
                        Triple("Relation", "Can exceed supply (Stock ≥ Supply).", "Never exceeds stock (Supply ≤ Stock).")
                    )
                ),
                DifferenceItem(
                    id = "diff_5_exp_inc_s",
                    chapterId = 5,
                    title = "Expansion of Supply vs Increase in Supply",
                    leftHeader = "Expansion of Supply",
                    rightHeader = "Increase in Supply",
                    rows = listOf(
                        Triple("Cause", "Rise in commodity's own price.", "Favourable non-price factors (better tech, subsidy)."),
                        Triple("Graph Effect", "Upward movement along SAME curve SS.", "Rightward shift of entire curve to S₁S₁.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_5_supply",
                    title = "Individual Supply Schedule",
                    caption = "Direct relationship between price and quantity supplied",
                    headers = listOf("Price (₹/kg)", "Quantity Supplied (kg)"),
                    rows = listOf(
                        listOf("10", "100"),
                        listOf("20", "200"),
                        listOf("30", "300"),
                        listOf("40", "400"),
                        listOf("50", "500")
                    )
                )
            ),
            formulas = listOf(
                EconomicFormula(
                    id = "form_5_cost",
                    chapterId = 5,
                    title = "Cost & Revenue Formulas",
                    expression = "TC = TFC + TVC  |  AC = TC/Q  |  MCₙ = TCₙ − TCₙ₋₁\nTR = P × Q  |  AR = TR/Q  |  MRₙ = TRₙ − TRₙ₋₁",
                    symbols = listOf("TFC = Fixed Cost", "TVC = Variable Cost", "Q = Quantity produced/sold"),
                    whenToUse = "For short-answer tables and market equilibrium calculations.",
                    commonMistake = "Don't divide TFC by Q when asked for Total Cost."
                )
            ),
            summaryPoints = listOf(
                "Supply is a flow concept backed by willingness and ability to sell; Stock is the static total inventory.",
                "Law of Supply shows a direct relationship: SS slopes upward from left to right.",
                "Major exception: Backward-bending labour supply curve (leisure preference at very high wages).",
                "Variations = price-driven movement along SS; Changes = non-price shifts of SS.",
                "Always remember AR = Price in every market structure."
            ),
            keyTerms = listOf("Total Output", "Stock", "Supply", "Backward Bending Curve", "TFC", "TVC", "Marginal Cost", "Average Revenue", "Marginal Revenue"),
            lastMinuteTips = listOf(
                "Always explain WHY labour supply bends backward using the trade-off between higher income and leisure time.",
                "Draw the supply curve starting above the origin (showing sellers require a minimum reserve price)."
            )
        ),

        // ============================================================
        // MODULE 6: FORMS OF MARKET
        // ============================================================
        ChapterModule(
            id = 6,
            numberLabel = "CH 06",
            title = "Forms of Market",
            shortTitle = "Forms of Market",
            category = "Microeconomics",
            estimatedMinutes = 32,
            introWhatItTeaches = "This chapter classifies markets by Place, Time, and Competition. It analyses four major market structures: Perfect Competition, Monopoly, Oligopoly, and Monopolistic Competition, plus how equilibrium market price is determined by demand and supply.",
            introWhyItMatters = "Equilibrium price determination (DD = SS), features of Perfect Competition vs Monopoly, and real-life examples of Oligopoly and Monopolistic Competition are central HSC board exam questions.",
            coreConceptsList = listOf(
                "Classification of Market: Place (Local/National/International), Time (Very Short/Short/Long/Very Long), Competition",
                "Perfect Competition: Features & Price Determination (DD = SS)",
                "Monopoly: Features & 7 Types (Private, Public, Legal, Natural, Simple, Discriminating, Voluntary)",
                "Oligopoly: Few dominant sellers, interdependence, price rigidity",
                "Monopolistic Competition: Product differentiation, selling cost, free entry/exit"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c6_sec1",
                    title = "Classification of Markets",
                    explanation = "A market in Economics is NOT just a physical bazaar—it is any arrangement where buyers and sellers establish contact to trade at a price. Markets are classified on three bases: (1) Place: Local (milk, vegetables), National (textiles, steel), International (crude oil, gold, electronics). (2) Time: Very Short Period (fixed supply, perishable), Short Period (variable inputs only), Long Period (all factors adjustable), Very Long Period (technology & population change). (3) Competition: Perfect vs Imperfect (Monopoly, Oligopoly, Monopolistic Competition).",
                    simpleTerms = "Online stock trading and WhatsApp orders are also markets because buyers and sellers agree on price.",
                    practicalExample = "Gold traded globally represents an International Market; daily fresh flowers sold in Dadar market represent a Local, Very Short Period market.",
                    keyPoints = listOf(
                        "Essential elements of a market: Buyers & Sellers, Commodity/Service, Price, Close Contact, Knowledge."
                    )
                ),
                ConceptSection(
                    id = "c6_sec2",
                    title = "Perfect Competition & Equilibrium Price",
                    explanation = "Under Perfect Competition, a large number of buyers and sellers trade strictly homogeneous (identical) products. No single firm can influence market price—firms are 'Price Takers' and the industry sets one uniform price where Market Demand equals Market Supply (DD = SS). Hence Price = AR = MR (horizontal line). Above equilibrium price, surplus forces price down; below it, shortage pushes price up.",
                    simpleTerms = "Imagine 500 identical grain farmers selling the exact same wheat grade—if one charges ₹2 extra, nobody buys from them.",
                    practicalExample = "Agricultural wholesale mandis and standardized commodity exchanges come closest to Perfect Competition.",
                    keyPoints = listOf(
                        "Large number of buyers & sellers, Homogeneous product, Free entry & exit.",
                        "Perfect knowledge, Perfect mobility of factors, Absence of transport cost.",
                        "No government intervention (laissez-faire policy)."
                    )
                ),
                ConceptSection(
                    id = "c6_sec3",
                    title = "Monopoly, Oligopoly & Monopolistic Competition",
                    explanation = "Monopoly (Mono = single, Poly = seller) has ONE firm controlling supply with NO close substitutes and strong entry barriers—it is a 'Price Maker' with downward-sloping AR > MR curves. Oligopoly has a FEW large rival firms (e.g., telecom, airlines, cement) showing intense interdependence, advertising wars, and uncertainty. Monopolistic Competition (Edward Chamberlin) blends competition and monopoly: many firms sell SIMILAR but differentiated products (soaps, toothpaste, shampoos) using heavy selling costs (advertising, packaging, celebrity endorsements).",
                    simpleTerms = "Monopoly = 1 king (Indian Railways). Oligopoly = 3–4 giants (Jio, Airtel, Vi). Monopolistic = dozens of brands fighting on scent, packaging & ads (Dove, Lux, Pears).",
                    practicalExample = "Price Discrimination in Monopoly: Electricity boards charge higher tariffs for commercial malls than domestic homes; cinemas offer student discounts.",
                    keyPoints = listOf(
                        "Types of Monopoly: Private, Public, Legal (patents), Natural, Simple, Discriminating, Voluntary.",
                        "Product Differentiation + Selling Cost are the defining hallmarks of Monopolistic Competition."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_6_pc",
                    chapterId = 6,
                    term = "Perfect Competition",
                    definition = "A market structure in which a large number of buyers and sellers buy and sell homogeneous products at a single uniform price with free entry and exit.",
                    simpleMeaning = "Many sellers, identical product, zero individual pricing power.",
                    keywords = listOf("large number", "homogeneous product", "single price", "price taker")
                ),
                DefinitionItem(
                    id = "def_6_mono",
                    chapterId = 6,
                    term = "Monopoly",
                    definition = "A market structure in which there is a single seller controlling the entire supply of a product that has no close substitutes and strong barriers to entry.",
                    simpleMeaning = "One seller, unique product, full control over supply/price.",
                    keywords = listOf("single seller", "no close substitute", "barriers to entry", "price maker")
                ),
                DefinitionItem(
                    id = "def_6_prod_diff",
                    chapterId = 6,
                    term = "Product Differentiation",
                    definition = "The practice by firms under monopolistic competition of distinguishing their product from rivals through brand name, packaging, design, flavour, quality, or service.",
                    simpleMeaning = "Making similar goods look, feel, or smell slightly unique to win loyal buyers.",
                    keywords = listOf("brand name", "packaging", "close substitutes", "Chamberlin")
                ),
                DefinitionItem(
                    id = "def_6_selling_cost",
                    chapterId = 6,
                    term = "Selling Cost",
                    definition = "Expenditure incurred by a firm solely to promote sales and persuade buyers to choose its brand over close substitutes (e.g., advertisements, free samples, displays).",
                    simpleMeaning = "Marketing and ad money spent to boost demand for your brand.",
                    keywords = listOf("advertising", "sales promotion", "monopolistic competition")
                )
            ),
            features = listOf(
                PointItem("Perfect Competition: Price Taker", "Individual firms accept the industry-determined equilibrium price (AR = MR = P)."),
                PointItem("Monopoly: Price Discrimination", "Ability to charge different prices to different customer groups for the same service."),
                PointItem("Oligopoly: Mutual Interdependence", "Every firm closely watches rival pricing and launch strategies before acting."),
                PointItem("Oligopoly: Group Behaviour / Cartels", "Firms may cooperate informally or form cartels (like OPEC) to stabilize prices."),
                PointItem("Monopolistic: Close Substitutes", "Firms hold mini-monopolies over their brand yet face competition from close substitutes."),
                PointItem("Monopolistic: Free Entry & Exit", "New brands can enter relatively easily in the long run.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_6_pc_mono",
                    chapterId = 6,
                    title = "Perfect Competition vs Monopoly",
                    leftHeader = "Perfect Competition",
                    rightHeader = "Monopoly",
                    rows = listOf(
                        Triple("Number of Sellers", "Very large number of sellers.", "Single seller."),
                        Triple("Product", "Strictly homogeneous.", "Unique with no close substitutes."),
                        Triple("Price Role", "Firm is a Price Taker.", "Firm is a Price Maker."),
                        Triple("Entry/Exit", "Free entry and exit.", "Strong barriers to entry."),
                        Triple("Price Discrimination", "Impossible (single uniform price).", "Possible (discriminating monopoly)."),
                        Triple("AR & MR Curves", "Horizontal line (AR = MR = P).", "Downward sloping (AR > MR).")
                    )
                ),
                DifferenceItem(
                    id = "diff_6_mono_mcomp",
                    chapterId = 6,
                    title = "Monopoly vs Monopolistic Competition",
                    leftHeader = "Monopoly",
                    rightHeader = "Monopolistic Competition",
                    rows = listOf(
                        Triple("Sellers", "Only one seller.", "Fairly large number of sellers."),
                        Triple("Substitutes", "No close substitutes.", "Many close substitutes exist."),
                        Triple("Selling Costs", "Minimal or unnecessary.", "Very high (ads, branding)."),
                        Triple("Entry", "Strictly restricted.", "Free entry and exit.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_6_eq",
                    title = "Market Equilibrium Schedule (Apples)",
                    caption = "Equilibrium occurs at ₹300/kg where Demand equals Supply (3,000 kg)",
                    headers = listOf("Price (₹/kg)", "Demand (kg)", "Supply (kg)", "Market Condition"),
                    rows = listOf(
                        listOf("100", "5000", "1000", "Excess Demand (Shortage)"),
                        listOf("200", "4000", "2000", "Excess Demand (Shortage)"),
                        listOf("300", "3000", "3000", "EQUILIBRIUM (DD = SS)"),
                        listOf("400", "2000", "4000", "Excess Supply (Surplus)"),
                        listOf("500", "1000", "5000", "Excess Supply (Surplus)")
                    )
                )
            ),
            summaryPoints = listOf(
                "Markets are grouped by Place, Time, and Degree of Competition.",
                "Perfect Competition: Price Taker, Homogeneous, AR = MR = P, equilibrium at DD = SS.",
                "Monopoly: Price Maker, Single Seller, No Close Substitutes, AR > MR.",
                "Oligopoly: Few dominant interdependent firms (e.g., telecom, cement, airlines).",
                "Monopolistic Competition: Most realistic daily retail market — Product Differentiation + Selling Costs."
            ),
            keyTerms = listOf("Price Taker", "Price Maker", "Homogeneous Product", "Equilibrium Price", "Price Discrimination", "Product Differentiation", "Selling Cost", "Oligopoly", "Cartel"),
            lastMinuteTips = listOf(
                "Always state the Equilibrium Condition explicitly in Perfect Competition answers: 'At ₹300, Quantity Demanded (3,000 kg) = Quantity Supplied (3,000 kg)'.",
                "Highlight Prof. Edward Chamberlin's name for Monopolistic Competition."
            )
        )
    )
}
