package com.example.data.content

import com.example.data.model.BoardAnswer

object BoardAnswersBank {
    val allAnswers: List<BoardAnswer> = listOf(
        // ---------------- CH 1 ----------------
        BoardAnswer("ba_1_1m", 1, 1, "Who coined the terms 'Microeconomics' and 'Macroeconomics'?", "1-Mark Precise",
            "Norwegian economist Ragnar Frisch coined the terms 'Microeconomics' and 'Macroeconomics' in 1933.",
            listOf("Ragnar Frisch", "1933"), "Always mention the year 1933 when possible."),
        BoardAnswer("ba_1_2m", 1, 2, "Distinguish between Slicing Method and Lumping Method.", "Distinguish",
            "1. Meaning: Slicing Method splits the entire economy into small individual units for microscopic study. Lumping Method divides the economy into broad aggregates.\n2. Used In: Slicing Method is used in Microeconomics. Lumping Method is used in Macroeconomics.\n3. Equilibrium: Slicing supports Partial Equilibrium; Lumping supports General Equilibrium.",
            listOf("small individual units", "aggregates", "Partial Equilibrium", "General Equilibrium"), "Draw two neat side-by-side columns in the board exam."),
        BoardAnswer("ba_1_4m", 1, 4, "Explain the scope of Microeconomics.", "Explain Point-wise",
            "Introduction: Microeconomics studies individual economic units and is primarily known as Price Theory.\n\n1. Theory of Product Pricing: Explains how the price of an individual commodity is determined by market forces of demand and supply.\n2. Theory of Factor Pricing: Explains how rewards are distributed to the four factors of production — rent to land, wages to labour, interest to capital, and profit to enterprise.\n3. Theory of Economic Welfare: Analyses efficient allocation of resources to maximize society's satisfaction across (a) efficiency in production, (b) efficiency in consumption, and (c) overall economic efficiency.",
            listOf("Product Pricing", "Factor Pricing", "Economic Welfare", "demand and supply", "Rent, Wages, Interest, Profit"), "Always write a 1-line intro + 3 clearly underlined sub-headings."),
        BoardAnswer("ba_1_6m", 1, 6, "Explain the features and importance of Macroeconomics.", "Long Answer",
            "Introduction: Macroeconomics, derived from the Greek word 'Makros' (large), analyses economy-wide aggregates such as national income, employment, and inflation.\n\nA. Features of Macroeconomics:\n1. Study of Aggregates: Examines total output, total demand, and general price level.\n2. Income Theory: Analyses how national income and employment fluctuate.\n3. General Equilibrium Analysis: Studies simultaneous balance and interdependence of all markets.\n4. Lumping Method: Groups economic variables into large sectors.\n5. Growth Models: Builds frameworks for economic development.\n\nB. Importance of Macroeconomics:\n1. Functioning of an Economy: Gives a clear snapshot of national growth and stability.\n2. Economic Fluctuations: Helps understand and control inflation, booms, and depressions.\n3. National Income Estimation: Essential for framing Union Budgets and five-year/long-term policy.\n4. Performance Evaluation: Compares India's economic progress across decades and nations.\n\nConclusion: Macroeconomics provides the big-picture blueprint needed for sound government policy and sustainable development.",
            listOf("Makros", "Aggregates", "Income Theory", "General Equilibrium", "Lumping Method", "Economic Fluctuations"), "For 6-mark answers, balance Introduction + Headed Points + 1-line Conclusion."),

        // ---------------- CH 2 ----------------
        BoardAnswer("ba_2_1m", 2, 1, "What is meant by the Point of Satiety?", "1-Mark Precise",
            "The Point of Satiety is the exact stage of consumption where Total Utility reaches its maximum, Marginal Utility becomes zero, and the consumer's want is completely satisfied.",
            listOf("Total Utility maximum", "Marginal Utility zero", "completely satisfied"), "Include both TU and MU in one crisp sentence."),
        BoardAnswer("ba_2_2m", 2, 2, "State with reason whether you agree: 'Utility and usefulness are the same.'", "Agree / Disagree",
            "No, I disagree with this statement.\nReasons:\n1. Utility means the want-satisfying power of any commodity, regardless of whether it is good or harmful (ethically neutral).\n2. Usefulness refers to the actual benefit or welfare a commodity delivers.\n3. Example: Cigarettes possess utility for a smoker because they satisfy a want, yet they have zero usefulness because they harm health.",
            listOf("disagree", "want-satisfying power", "ethically neutral", "actual benefit"), "Always begin line 1 explicitly with 'No, I disagree' or 'Yes, I agree'."),
        BoardAnswer("ba_2_3m", 2, 3, "Explain any three types of Utility with examples.", "Explain Point-wise",
            "1. Form Utility: Created when the shape or structure of a raw material is transformed into a useful product. Example: Wood converted into furniture.\n2. Place Utility: Created when goods are transported from a place of abundance to a place of scarcity. Example: Ratnagiri mangoes sent to Delhi.\n3. Time Utility: Created when goods are stored during abundance and made available during scarcity. Example: Storing umbrellas for monsoon or grain in warehouses.",
            listOf("Form Utility", "Place Utility", "Time Utility", "shape", "transported", "stored"), "Pair every type with one crisp real-world example."),
        BoardAnswer("ba_2_4m", 2, 4, "Explain the relationship between Total Utility (TU) and Marginal Utility (MU).", "Analytical + Schedule",
            "Introduction: TU is the sum of utilities from all units consumed (ΣMU), whereas MU is the additional utility from one extra unit (TUₙ − TUₙ₋₁).\n\n1. Initial Stage: For the first unit, TU and MU are equal (TU₁ = MU₁ = 10).\n2. Rising Stage: As more units are consumed, MU remains positive but continuously declines, while TU rises at a diminishing rate (units 2 to 5).\n3. Point of Satiety: At the 6th unit, MU becomes zero (0) and TU reaches its maximum (30 utils).\n4. Disutility Stage: Beyond satiety (7th unit), MU becomes negative (−2) and TU begins to fall (28 utils).",
            listOf("TU₁ = MU₁", "diminishing rate", "Point of Satiety", "MU = 0", "Disutility", "negative"), "Draw a mini TU/MU diagram right beside these 4 points to earn full marks effortlessly."),
        BoardAnswer("ba_2_6m", 2, 6, "State and explain the Law of Diminishing Marginal Utility with its exceptions.", "Long Answer",
            "Statement (Prof. Alfred Marshall): 'Other things remaining constant, the additional benefit which a person derives from a given increase in his stock of a thing diminishes with every increase in the stock that he already has.'\n\nExplanation: When a rational consumer takes successive identical units of a commodity continuously (e.g., apples 1 to 7), want intensity drops steadily. Consequently, MU falls from 10 to 0 (satiety at unit 6) and turns negative (−2 at unit 7) while TU peaks at 30 and falls to 28.\n\nExceptions to the Law:\n1. Hobbies (Stamp/Coin collection): Collectors gain increasing pleasure from rare additions — violates homogeneity & continuity.\n2. Miser: Every additional rupee appears to add greater greed — violates rationality.\n3. Addictions: A drunkard craves more liquor with each drink — violates rationality.\n4. Power: Desire for political authority tends to rise with power gained.\n5. Money: Many argue MU of money never hits zero, though economists note its marginal utility still falls gradually at very high wealth levels.\n\nConclusion: Most exceptions are only apparent because they violate core assumptions of rationality, continuity, or homogeneity.",
            listOf("Alfred Marshall", "Other things remaining constant", "diminishes", "Hobbies", "Miser", "Addictions", "violates assumptions"), "Write the exact assumption violated beside each exception."),

        // ---------------- CH 3 ----------------
        BoardAnswer("ba_3_1m", 3, 1, "Write the economic formula for effective Demand.", "1-Mark Precise",
            "Demand = Desire + Willingness to Pay + Ability to Pay (at a given price and time period).",
            listOf("Desire", "Willingness", "Ability to Pay", "given price"), "Never omit 'given price and time period'."),
        BoardAnswer("ba_3_2m", 3, 2, "What is Giffen's Paradox?", "2-Mark Concept",
            "Observed by Sir Robert Giffen, Giffen's Paradox is an exception to the Law of Demand involving inferior staple goods. When the price of an inferior staple (e.g., bajra or coarse bread) falls, poor households experience higher real income and spend the savings on superior goods (wheat/rice), causing the quantity demanded of the inferior good to fall alongside its price.",
            listOf("Sir Robert Giffen", "inferior goods", "real income", "exception to Law of Demand"), "Name Sir Robert Giffen clearly."),
        BoardAnswer("ba_3_3m", 3, 3, "Explain any three types of Demand with examples.", "Explain Point-wise",
            "1. Direct Demand: Demand for finished consumer goods that satisfy wants directly (e.g., food, clothes, books).\n2. Derived (Indirect) Demand: Demand for factors of production needed to produce final goods (e.g., labour and machinery demand).\n3. Complementary (Joint) Demand: Two or more goods demanded together to satisfy a single want (e.g., car and petrol, pen and ink).",
            listOf("Direct Demand", "Derived Demand", "Complementary", "Joint Demand"), "You can also cite Composite (electricity) or Competitive (tea & coffee)."),
        BoardAnswer("ba_3_4m", 3, 4, "Explain the reasons why the demand curve slopes downward from left to right.", "Analytical",
            "1. Law of Diminishing Marginal Utility (DMU): Consumers pay lower prices for extra units because each additional unit offers lower marginal satisfaction.\n2. Income Effect: When price falls, a consumer's real purchasing power increases, enabling purchase of more units.\n3. Substitution Effect: When a good becomes cheaper relative to substitutes, buyers switch toward it.\n4. Multi-purpose Uses: Lower prices encourage using goods like electricity or milk for less urgent purposes too.\n5. Entry of New Consumers: Lower prices attract buyers who previously could not afford the product.",
            listOf("Law of DMU", "Income Effect", "Substitution Effect", "Multi-purpose Uses", "New Consumers"), "Ensure 'Income Effect' and 'Substitution Effect' are highlighted."),
        BoardAnswer("ba_3_6m", 3, 6, "State and explain the Law of Demand with its assumptions and exceptions.", "Long Answer",
            "Statement (Prof. Alfred Marshall): 'Other things being equal, higher the price of a commodity, smaller is the quantity demanded and lower the price of a commodity, larger is the quantity demanded.' Symbolically: Dx = f(Px).\n\nAssumptions: Constant income, constant population, fixed prices of substitutes and complements, no future price expectations, unchanged tastes/habits, and unchanged taxation policy.\n\nSchedule & Diagram Explanation: As price drops from ₹50 to ₹10, demand expands from 1 kg to 5 kg. Plotting price on Y-axis and quantity on X-axis gives a downward-sloping demand curve DD from left to right.\n\nExceptions (Upward-sloping DD):\n1. Giffen's Paradox (inferior staples)\n2. Prestige / Veblen Goods (diamonds, antiques)\n3. Speculation (buying rising shares expecting further rise)\n4. Price Illusion (higher price assumed better quality)\n5. Ignorance of market prices\n6. Habitual goods (tea, tobacco).\n\nConclusion: Despite specific exceptions, the Law of Demand accurately explains everyday inverse buyer behaviour.",
            listOf("Alfred Marshall", "Dx = f(Px)", "inverse relationship", "Giffen's Paradox", "Prestige Goods", "Speculation", "Price Illusion"), "Include a tiny 5-row schedule table inside your written answer."),

        // ---------------- CH 4 ----------------
        BoardAnswer("ba_4_1m", 4, 1, "What is the shape of a Unitary Elastic Demand Curve?", "1-Mark Precise",
            "A Unitary Elastic Demand Curve (Ed = 1) is a Rectangular Hyperbola sloping downward from left to right.",
            listOf("Rectangular Hyperbola", "Ed = 1"), "Spell 'Rectangular Hyperbola' correctly."),
        BoardAnswer("ba_4_2m", 4, 2, "Distinguish between Relatively Elastic and Relatively Inelastic Demand.", "Distinguish",
            "1. Percentage Response: In Relatively Elastic (Ed > 1), %ΔQ > %ΔP. In Relatively Inelastic (Ed < 1), %ΔQ < %ΔP.\n2. Slope: Ed > 1 is a flatter curve; Ed < 1 is a steeper curve.\n3. Examples: Luxuries (AC, car) are elastic; necessities (salt, milk) are inelastic.",
            listOf("Ed > 1", "Ed < 1", "flatter", "steeper", "luxuries", "necessities"), "Write exact inequalities (>1, <1)."),
        BoardAnswer("ba_4_4m", 4, 4, "Explain the three methods of measuring Price Elasticity of Demand.", "Explain Point-wise",
            "1. Ratio / Percentage Method: Measures Ed as (%ΔQ / %ΔP) = (ΔQ / ΔP) × (P / Q). Gives an exact numerical value.\n2. Total Expenditure (Outlay) Method: Compares Total Spending (P × Q) before and after a price change. Opposite movement = Ed > 1; unchanged TE = Ed = 1; same movement = Ed < 1.\n3. Point / Geometric Method: On a linear demand curve AB, elasticity at any point = Lower Segment / Upper Segment (midpoint = 1, upper half > 1, lower half < 1).",
            listOf("Percentage Method", "Total Expenditure", "Geometric Method", "Lower Segment / Upper Segment"), "Include all 3 exact formulas cleanly."),
        BoardAnswer("ba_4_6m", 4, 6, "Explain the five types of Price Elasticity of Demand with diagrams.", "Long Answer",
            "Introduction: Price Elasticity (Ed) measures the degree of responsiveness of quantity demanded to a change in price.\n\n1. Perfectly Elastic (Ed = ∞): Slight price rise drops demand to zero. Curve is horizontal parallel to X-axis (theoretical).\n2. Perfectly Inelastic (Ed = 0): Any price change yields zero change in demand (e.g., salt, insulin). Curve is vertical parallel to Y-axis.\n3. Unitary Elastic (Ed = 1): %ΔQ equals %ΔP. Curve is a rectangular hyperbola.\n4. Relatively Elastic (Ed > 1): %ΔQ exceeds %ΔP (e.g., luxury goods). Flatter downward curve.\n5. Relatively Inelastic (Ed < 1): %ΔQ is less than %ΔP (e.g., basic necessities). Steeper downward curve.\n\nConclusion: Elasticity guides firms in pricing strategy and governments in indirect taxation.",
            listOf("Ed = ∞", "Ed = 0", "Ed = 1", "Ed > 1", "Ed < 1", "horizontal", "vertical", "rectangular hyperbola"), "Draw 5 small labeled axes cleanly side by side or stacked."),

        // ---------------- CH 5 ----------------
        BoardAnswer("ba_5_1m", 5, 1, "Write the formula for Marginal Cost (MC).", "1-Mark Precise",
            "MCₙ = TCₙ − TCₙ₋₁ (additional cost of producing one extra unit).",
            listOf("TCₙ − TCₙ₋₁"), "Check subscript notation."),
        BoardAnswer("ba_5_2m", 5, 2, "Distinguish between Stock and Supply.", "Distinguish",
            "1. Meaning: Stock is the total quantity held by a seller for potential sale. Supply is the portion of stock actually offered for sale at a specific price.\n2. Nature: Stock is a static concept (point in time); Supply is a flow concept (period of time).\n3. Limit: Stock can exceed supply, whereas Supply can never exceed Stock (Supply ≤ Stock).",
            listOf("static concept", "flow concept", "Supply ≤ Stock"), "Include the inequality Supply ≤ Stock."),
        BoardAnswer("ba_5_4m", 5, 4, "Explain the exceptions to the Law of Supply.", "Explain Point-wise",
            "Introduction: The Law of Supply shows a direct price–quantity relationship, producing an upward-sloping SS curve. However, exceptions exist:\n1. Supply of Labour (Backward Bending Curve): Above a high wage level, workers prefer extra leisure over extra work, reducing hours supplied.\n2. Agricultural Goods: Output depends on seasons/monsoons and cannot be raised immediately even if prices jump.\n3. Urgent Need for Cash: Financially pressed sellers sell larger stocks even at falling prices.\n4. Perishable Goods: Fresh milk, fish, and vegetables must be sold rapidly regardless of lower prices.\n5. Rare Goods: Antiques and vintage paintings have strictly fixed supply regardless of high prices.",
            listOf("Backward Bending", "leisure", "Agricultural Goods", "Urgent Need for Cash", "Perishable", "Rare Goods"), "Draw the small backward-bending labour supply curve for extra polish."),

        // ---------------- CH 6 ----------------
        BoardAnswer("ba_6_1m", 6, 1, "What is Selling Cost?", "1-Mark Precise",
            "Selling cost is expenditure incurred by a firm solely to promote sales and persuade buyers to prefer its brand—such as advertising, packaging, and free samples.",
            listOf("promote sales", "advertising", "monopolistic competition"), "Typical of Monopolistic Competition."),
        BoardAnswer("ba_6_2m", 6, 2, "State with reason whether you agree: 'Under perfect competition, price is determined by a single firm.'", "Agree / Disagree",
            "No, I disagree.\nUnder Perfect Competition, a single firm is a 'Price Taker', not a price maker. Because there are a large number of sellers supplying strictly homogeneous products, the industry sets one uniform equilibrium price where Market Demand equals Market Supply (DD = SS), and every firm accepts that price.",
            listOf("disagree", "Price Taker", "homogeneous", "industry", "DD = SS"), "Clearly distinguish Firm (price taker) vs Industry (price maker)."),
        BoardAnswer("ba_6_4m", 6, 4, "Explain the main features of Monopolistic Competition.", "Explain Point-wise",
            "Introduction: Propounded by Prof. Edward Chamberlin, Monopolistic Competition combines features of both Monopoly and Perfect Competition.\n1. Fairly Large Number of Sellers: Many independent brands compete, though fewer than perfect competition.\n2. Product Differentiation: Brands differentiate close substitutes via name, design, flavour, or packaging.\n3. Selling Costs: Heavy spending on advertisements, displays, and endorsements.\n4. Free Entry and Exit: New firms can enter or leave the industry in the long run.\n5. Close Substitutes: Each product has close substitutes, giving elastic demand.\n6. Concept of Group: Chamberlin uses 'Group' instead of 'Industry' for similar differentiated goods.",
            listOf("Edward Chamberlin", "Product Differentiation", "Selling Costs", "Free Entry and Exit", "Close Substitutes"), "Highlight Chamberlin's name in line 1."),
        BoardAnswer("ba_6_6m", 6, 6, "Explain Price Determination under Perfect Competition with a schedule and diagram.", "Long Answer",
            "Introduction: Under Perfect Competition, uniform equilibrium price is determined by the interaction of Market Demand (DD) and Market Supply (SS) of the entire industry.\n\nSchedule Explanation:\nAt ₹100/kg, Demand (5,000 kg) > Supply (1,000 kg) ⇒ Excess Demand (Shortage) pushes price upward.\nAt ₹300/kg, Demand (3,000 kg) = Supply (3,000 kg) ⇒ EQUILIBRIUM PRICE (no shortage, no surplus).\nAt ₹500/kg, Supply (5,000 kg) > Demand (1,000 kg) ⇒ Excess Supply (Surplus) pushes price downward.\n\nDiagram Explanation: Equilibrium point E marks the intersection of downward-sloping DD and upward-sloping SS at price P* (₹300) and quantity Q* (3,000 kg).\n\nConclusion: Every individual firm is a Price Taker and faces a horizontal price line where P = AR = MR.",
            listOf("Market Demand", "Market Supply", "Equilibrium Point E", "Excess Demand", "Excess Supply", "P = AR = MR"), "Always include the 5-row equilibrium schedule."),

        // ---------------- CH 7 ----------------
        BoardAnswer("ba_7_1m", 7, 1, "Which value is always taken as the Base Year index number?", "1-Mark Precise",
            "The Base Year index number is always taken as 100.",
            listOf("100"), "One short, accurate line."),
        BoardAnswer("ba_7_2m", 7, 2, "Distinguish between Laspeyres and Paasche Index Numbers.", "Distinguish",
            "1. Weights Used: Laspeyres uses Base Year quantities (q₀). Paasche uses Current Year quantities (q₁).\n2. Formula: Laspeyres = (Σp₁q₀ / Σp₀q₀) × 100; Paasche = (Σp₁q₁ / Σp₀q₁) × 100.\n3. Practicality: Laspeyres is easier to update yearly; Paasche needs fresh quantity surveys each year.",
            listOf("q₀", "q₁", "Σp₁q₀ / Σp₀q₀", "Σp₁q₁ / Σp₀q₁"), "Memory trick: L = Last/base, P = Present/current."),
        BoardAnswer("ba_7_4m", 7, 4, "Explain the significance of Index Numbers in Economics.", "Explain Point-wise",
            "1. Framing Suitable Policies: Guides government decisions on wages, DA (Dearness Allowance), subsidies, and inflation control.\n2. Studying Trends & Tendencies: Tracks long-term shifts in prices, industrial output, imports, and exports.\n3. Forecasting Future Activity: Helps business leaders anticipate demand cycles and plan investments.\n4. Measurement of Inflation: CPI and WPI measure changes in the general price level and purchasing power of money.\n5. Converting Nominal to Real Data: Deflates nominal income to reveal true real economic growth.",
            listOf("Dearness Allowance", "Trends", "Forecasting", "Inflation", "Deflating"), "Mention 'Barometers of Economic Activity' in your intro."),

        // ---------------- CH 8 ----------------
        BoardAnswer("ba_8_1m", 8, 1, "What is Double Counting?", "1-Mark Precise",
            "Double counting is the error of counting the value of an intermediate commodity more than once while estimating National Income, inflating the result.",
            listOf("intermediate commodity", "more than once", "inflating"), "Give a 3-word example like wheat/flour/bread if helpful."),
        BoardAnswer("ba_8_2m", 8, 2, "Distinguish between GDP and GNP.", "Distinguish",
            "1. Basis: GDP measures output within domestic geographical borders. GNP measures output by a country's residents anywhere in the world.\n2. Foreign Income: GDP excludes Net Factor Income from Abroad (R − P); GNP includes (R − P).\n3. Formula: GDP = C + I + G + (X − M); GNP = GDP + (R − P).",
            listOf("domestic territory", "residents", "R − P", "GDP + (R − P)"), "State both formulas accurately."),
        BoardAnswer("ba_8_4m", 8, 4, "Explain the Output Method of measuring National Income and its precautions.", "Explain Point-wise",
            "Introduction: Also known as the Product or Inventory Method, it estimates NI either by summing the market value of final goods & services OR summing Value Added at each production stage.\n\nFormula: NI = (Value of Final Output) − Depreciation − Net Indirect Taxes + (R − P).\n\nPrecautions:\n1. Avoid Double Counting (count only final goods or Value Added).\n2. Exclude value of second-hand goods sold.\n3. Include imputed value of self-consumed farm output.\n4. Deduct indirect taxes and add subsidies to arrive at factor cost.\n5. Exclude unpaid household services.",
            listOf("Value Added", "Double Counting", "second-hand goods", "self-consumed", "Depreciation"), "State the exact Wheat→Flour→Bread example."),
        BoardAnswer("ba_8_6m", 8, 6, "Explain the Theoretical and Practical difficulties in measuring National Income.", "Long Answer",
            "Introduction: Accurate National Income calculation is especially challenging in developing countries like India.\n\nA. Theoretical (Conceptual) Difficulties:\n1. Transfer Payments (pensions, scholarships — excluded).\n2. Unpaid Services (homemakers' care, hobbies).\n3. Illegal Income (black market, smuggling).\n4. Production for Self-Consumption (farmers consuming own crops).\n5. Valuation of Government Services (defence, justice have no market price).\n6. Changing Price Levels (inflation distorts comparisons).\n\nB. Practical (Statistical) Difficulties:\n1. Problem of Double Counting.\n2. Existence of Non-Monetized Sector (barter in rural areas).\n3. Inadequate and Unreliable Data.\n4. Depreciation Estimation difficulties.\n5. Illiteracy and Ignorance among small producers.\n6. Lack of Occupational Specialization.\n\nConclusion: Strengthening digital records and formal accounting helps reduce statistical errors over time.",
            listOf("Transfer Payments", "Unpaid Services", "Non-Monetized Sector", "Double Counting", "Illegal Income", "Depreciation"), "Separate A. Theoretical and B. Practical headings clearly."),

        // ---------------- CH 9 ----------------
        BoardAnswer("ba_9_1m", 9, 1, "Which Article of the Indian Constitution refers to the Union Budget?", "1-Mark Precise",
            "Article 112 of the Constitution of India refers to the Annual Financial Statement (Union Budget).",
            listOf("Article 112", "Annual Financial Statement"), "Great 1-mark recall point."),
        BoardAnswer("ba_9_2m", 9, 2, "Distinguish between Direct Tax and Indirect Tax.", "Distinguish",
            "1. Shifting of Burden: Direct Tax burden cannot be shifted (paid by same person). Indirect Tax burden is shifted to the final buyer.\n2. Levied On: Direct Tax is on income/wealth; Indirect Tax is on goods and services.\n3. Equity: Direct Tax is progressive; Indirect Tax has a regressive tendency.\n4. Examples: Income Tax, Corporate Tax vs GST, Customs Duty.",
            listOf("cannot be shifted", "shifted", "progressive", "GST"), "Contrast Income Tax vs GST."),
        BoardAnswer("ba_9_4m", 9, 4, "Explain the reasons for growth in Public Expenditure in India.", "Explain Point-wise",
            "1. Increase in Population: Greater demand for schools, hospitals, sanitation, and rations.\n2. Defence Expenditure: Modernizing armed forces and securing borders.\n3. Rapid Urbanization: Need for metros, drainage, water supply, and housing.\n4. Industrial & Infrastructure Development: Highways, ports, power grids, and digital systems.\n5. Welfare State Concept: Subsidies, rural employment guarantees, pensions, and scholarships.\n6. Inflation: Rising price levels increase government operating and project costs.",
            listOf("Population", "Defence", "Urbanization", "Infrastructure", "Welfare State", "Inflation"), "Link examples directly to India."),

        // ---------------- CH 10 ----------------
        BoardAnswer("ba_10_1m", 10, 1, "Who regulates the Capital Market in India?", "1-Mark Precise",
            "The Securities and Exchange Board of India (SEBI) regulates the Capital Market in India.",
            listOf("SEBI"), "Note: RBI regulates Money Market; SEBI regulates Capital Market."),
        BoardAnswer("ba_10_2m", 10, 2, "Distinguish between Money Market and Capital Market.", "Distinguish",
            "1. Maturity: Money Market deals in short-term funds (≤ 1 year); Capital Market deals in long-term funds (> 1 year).\n2. Regulator: RBI regulates Money Market; SEBI regulates Capital Market.\n3. Instruments: T-Bills, CP, CD, Call Money vs Shares, Debentures, Bonds.\n4. Purpose: Working capital liquidity vs long-term expansion and infrastructure.",
            listOf("1 year", "RBI", "SEBI", "T-Bills", "Shares"), "Ensure both regulator and tenure are highlighted."),
        BoardAnswer("ba_10_4m", 10, 4, "Explain the main functions of the Reserve Bank of India (RBI).", "Explain Point-wise",
            "Introduction: Established in 1935 and nationalized in 1949, the RBI is India's apex central bank.\n1. Issue of Currency Notes: Sole authority to print currency notes (except ₹1 notes & coins issued by Ministry of Finance).\n2. Banker to the Government: Maintains government accounts, manages public debt, and advises fiscal policy.\n3. Banker's Bank & Lender of Last Resort: Holds CRR reserves of commercial banks and provides emergency liquidity.\n4. Custodian of Foreign Exchange Reserves: Manages gold and forex reserves to stabilize the rupee.\n5. Controller of Credit: Uses Quantitative tools (Repo, Bank Rate, CRR, SLR, OMO) and Qualitative tools (Margin, Moral Suasion, Rationing).",
            listOf("1935", "Issue of Currency", "Banker to Government", "Lender of Last Resort", "Controller of Credit", "CRR, SLR"), "Always mention the ₹1 note exception in point 1."),

        // ---------------- CH 11 ----------------
        BoardAnswer("ba_11_1m", 11, 1, "What is Entrepot Trade?", "1-Mark Precise",
            "Entrepot Trade is the purchase of goods from one country for the purpose of re-exporting them to another country after sorting, repacking, or minimal processing.",
            listOf("re-exporting", "one country", "another country"), "Example: importing rough diamonds & re-exporting polished ones."),
        BoardAnswer("ba_11_2m", 11, 2, "Distinguish between Balance of Trade (BOT) and Balance of Payments (BOP).", "Distinguish",
            "1. Scope: BOT is a narrow concept (a component of BOP). BOP is a broad, comprehensive record.\n2. Items: BOT covers ONLY visible physical goods (X − M). BOP covers visible goods, invisible services, transfers, and capital flows.\n3. Balance: BOT may be surplus, deficit, or balanced; BOP always balances in an accounting sense.",
            listOf("visible goods", "invisible services", "capital flows", "X − M"), "Keep the distinction between visible & invisible crystal clear."),
        BoardAnswer("ba_11_4m", 11, 4, "Explain the role of Foreign Trade in India's economic development.", "Explain Point-wise",
            "1. Earns Foreign Exchange: Essential to pay for crude oil, capital machinery, and strategic imports.\n2. Encourages Investment: Larger global market attracts domestic expansion and Foreign Direct Investment (FDI).\n3. Division of Labour & Specialization: Allows India to focus on comparative strengths like IT, pharma, and gems.\n4. Price Stability: Imports offset domestic shortages while exports stabilize excess supply.\n5. Optimum Allocation of Resources: Channelizes land, labour, and capital into high-productivity sectors.\n6. Employment & Global Reputation: Generates jobs and builds trust in 'Made in India' brands.",
            listOf("Foreign Exchange", "Investment", "Specialization", "Price Stability", "Employment"), "Add a crisp 1-line intro linking globalization.")
    )

    fun answersForChapter(chapterId: Int): List<BoardAnswer> =
        allAnswers.filter { it.chapterId == chapterId }
}
