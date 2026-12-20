package com.example.data.content

import com.example.data.model.ChapterModule
import com.example.data.model.ConceptSection
import com.example.data.model.DataSchedule
import com.example.data.model.DefinitionItem
import com.example.data.model.DifferenceItem
import com.example.data.model.EconomicFormula
import com.example.data.model.EconomicLaw
import com.example.data.model.PointItem

object ChaptersPart1 {
    val chapters: List<ChapterModule> = listOf(
        // ============================================================
        // MODULE 1: INTRODUCTION TO MICRO AND MACRO ECONOMICS
        // ============================================================
        ChapterModule(
            id = 1,
            numberLabel = "CH 01",
            title = "Introduction to Micro and Macro Economics",
            shortTitle = "Micro & Macro",
            category = "Foundations",
            estimatedMinutes = 25,
            introWhatItTeaches = "This opening chapter introduces the two main branches of modern economics: Microeconomics (studying individual units like a consumer, firm, or product price) and Macroeconomics (studying the economy as a whole, including national income, inflation, employment, and economic growth).",
            introWhyItMatters = "Every subsequent chapter in Class 12 Economics belongs to either Micro (Chapters 2–6) or Macro (Chapters 7–11). Understanding the scope, assumptions, and interdependence of both branches builds the foundation for writing precise board distinctions and analytical answers.",
            coreConceptsList = listOf(
                "Origin of words Micro (Mikros) and Macro (Makros)",
                "Scope of Microeconomics: Product Pricing, Factor Pricing, Economic Welfare",
                "Scope of Macroeconomics: Income & Employment, General Price Level, Growth, Distribution",
                "Slicing Method vs Lumping Method",
                "Partial Equilibrium vs General Equilibrium",
                "Importance and Limitations of both branches"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c1_sec1",
                    title = "Origin and Meaning of Microeconomics",
                    explanation = "The term 'Micro' comes from the Greek word 'Mikros', meaning small or a millionth part. Microeconomics studies the economic behaviour of individual decision-making units such as a single household, an individual producer, a specific firm, or the price of one commodity like wheat or cotton. The term was coined and popularized in modern economic analysis by Norwegian economist Ragnar Frisch in 1933.",
                    simpleTerms = "Think of Microeconomics as zooming in with a microscope on one shop, one customer, or one product's price rather than the entire country.",
                    practicalExample = "Studying why a bakery in Pune raised the price of bread from ₹35 to ₹40, or how many hours a carpenter works at ₹600 per day, falls under Microeconomics.",
                    keyPoints = listOf(
                        "Uses the Slicing Method: divides the whole economy into tiny individual slices for close study.",
                        "Relies on 'Ceteris Paribus' (other things remaining constant).",
                        "Core central theme: Price Theory (how individual prices are determined)."
                    )
                ),
                ConceptSection(
                    id = "c1_sec2",
                    title = "Scope of Microeconomics",
                    explanation = "Microeconomics covers three main theoretical areas: (1) Theory of Product Pricing — explains how prices of goods and services are determined through market forces of demand and supply; (2) Theory of Factor Pricing — explains how rewards are paid to the four factors of production: rent for land, wages for labour, interest for capital, and profit for enterprise; (3) Theory of Economic Welfare — examines efficient allocation of resources to maximize society's satisfaction across production, consumption, and overall economic efficiency.",
                    simpleTerms = "Product pricing asks 'What should a shirt cost?'. Factor pricing asks 'What should the tailor earn?'. Economic welfare asks 'Are resources used without waste?'",
                    practicalExample = "Determining the equilibrium wage of IT engineers in Mumbai and checking whether factories allocate raw materials efficiently belong to Factor Pricing and Welfare Economics.",
                    keyPoints = listOf(
                        "Theory of Product Pricing: Demand Analysis + Supply Analysis.",
                        "Theory of Factor Pricing: Rent, Wages, Interest, Profit.",
                        "Theory of Economic Welfare: Efficiency in Production, Consumption, and Overall Efficiency."
                    )
                ),
                ConceptSection(
                    id = "c1_sec3",
                    title = "Origin and Scope of Macroeconomics",
                    explanation = "The term 'Macro' derives from the Greek word 'Makros', meaning large. Macroeconomics analyses the economy as a complete system using aggregates such as National Income, Total Employment, Aggregate Demand, Aggregate Supply, General Price Level, and Economic Growth. John Maynard Keynes' landmark 1936 book 'General Theory of Employment, Interest and Money' propelled Macroeconomics to prominence.",
                    simpleTerms = "Think of Macroeconomics as taking a satellite view of India's entire economy—measuring total jobs, total production, and average inflation together.",
                    practicalExample = "Measuring whether India's GDP grew by 7%, tracking national CPI inflation, or designing the RBI's repo rate policy are macroeconomic activities.",
                    keyPoints = listOf(
                        "Uses the Lumping Method: splits the economy into big aggregate lumps.",
                        "Studies General Equilibrium across all interconnected markets simultaneously.",
                        "Core central theme: Theory of Income and Employment."
                    )
                ),
                ConceptSection(
                    id = "c1_sec4",
                    title = "Interdependence of Micro and Macro Economics",
                    explanation = "Although separate branches, Microeconomics and Macroeconomics depend heavily on each other. Macroeconomic aggregates like National Income are built from individual incomes studied in Microeconomics. Conversely, an individual firm's pricing and hiring decisions depend on macroeconomic conditions such as inflation, tax policy, interest rates, and overall business cycles.",
                    simpleTerms = "You cannot understand a forest without knowing what trees are, and you cannot judge a tree's survival without knowing the forest's climate.",
                    practicalExample = "During a nationwide recession (Macro), even a well-managed automobile showroom (Micro) experiences lower car sales and reduces inventory.",
                    keyPoints = listOf(
                        "Macro totals are aggregations of micro units.",
                        "Micro behaviour is shaped by macro environment (inflation, taxes, GDP growth).",
                        "Sound government policy requires combining both analyses."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_1_micro",
                    chapterId = 1,
                    term = "Microeconomics",
                    definition = "The branch of economics that studies the economic behaviour of individual units such as a consumer, a firm, a household, an industry, or a particular commodity's price.",
                    simpleMeaning = "Study of small, individual parts of the economy.",
                    keywords = listOf("individual units", "particular firm", "price theory", "small part")
                ),
                DefinitionItem(
                    id = "def_1_macro",
                    chapterId = 1,
                    term = "Macroeconomics",
                    definition = "The branch of economics that examines large aggregates and averages of the entire economy, including national income, total employment, total output, general price level, and economic growth.",
                    simpleMeaning = "Study of the whole economy using big totals and averages.",
                    keywords = listOf("aggregates", "entire economy", "national income", "general price level")
                ),
                DefinitionItem(
                    id = "def_1_partial",
                    chapterId = 1,
                    term = "Partial Equilibrium",
                    definition = "An analytical approach that isolates a single economic unit or market and studies its balance while assuming all other factors remain constant.",
                    simpleMeaning = "Checking balance in one market while freezing everything else.",
                    keywords = listOf("single unit", "other things constant", "ceteris paribus")
                ),
                DefinitionItem(
                    id = "def_1_general",
                    chapterId = 1,
                    term = "General Equilibrium",
                    definition = "An analytical approach that studies the simultaneous balance and mutual interdependence of all sectors and markets within an economy.",
                    simpleMeaning = "Checking how all markets affect each other together.",
                    keywords = listOf("functional relationship", "interdependence", "whole economy")
                ),
                DefinitionItem(
                    id = "def_1_slicing",
                    chapterId = 1,
                    term = "Slicing Method",
                    definition = "The technique used in Microeconomics to split the entire economy into small individual parts for separate, microscopic examination.",
                    simpleMeaning = "Cutting the economy into small pieces to study each closely.",
                    keywords = listOf("individual units", "detailed study", "microscopic")
                ),
                DefinitionItem(
                    id = "def_1_lumping",
                    chapterId = 1,
                    term = "Lumping Method",
                    definition = "The technique used in Macroeconomics to divide the economy into broad aggregate groups such as total consumption, total saving, and total investment.",
                    simpleMeaning = "Grouping the economy into big aggregate blocks.",
                    keywords = listOf("aggregates", "big lumps", "whole economy")
                )
            ),
            features = listOf(
                PointItem("Study of Individual Units (Micro)", "Examines single firms, specific households, and individual prices rather than national totals.", "One cotton textile mill's output."),
                PointItem("Price Theory (Micro)", "Focuses on price determination of both goods/services and factors of production.", "Determining wage rates and rent."),
                PointItem("Partial Equilibrium (Micro)", "Isolates one variable while applying the ceteris paribus assumption.", "Studying demand assuming income is fixed."),
                PointItem("Based on Certain Assumptions (Micro)", "Assumes perfect competition, full employment, pure capitalism, and rational behaviour."),
                PointItem("Study of Aggregates (Macro)", "Analyses economy-wide variables like GDP, aggregate demand, and general inflation.", "India's total annual food grain output."),
                PointItem("Income Theory (Macro)", "Explains how national income and employment fluctuate during booms and depressions."),
                PointItem("General Equilibrium Analysis (Macro)", "Considers feedback links among goods, money, labour, and foreign trade markets."),
                PointItem("Growth Models (Macro)", "Provides frameworks to accelerate sustainable development, especially in developing nations.")
            ),
            prosTitle = "Importance of Micro & Macro Economics",
            advantages = listOf(
                PointItem("Price Determination (Micro)", "Helps firms decide optimal prices for products and rewards for factors of production."),
                PointItem("Free Market Understanding (Micro)", "Explains how decentralized buyers and sellers coordinate millions of decisions without central commands."),
                PointItem("Business Decisions (Micro)", "Guides entrepreneurs on production costs, output targets, and profit maximization."),
                PointItem("Functioning of Economy (Macro)", "Reveals overall economic performance, inflation trends, and structural bottlenecks."),
                PointItem("Economic Policy Formulation (Macro)", "Supports government budgets, taxation, RBI monetary control, and employment programs.")
            ),
            consTitle = "Limitations of Micro & Macro Economics",
            disadvantages = listOf(
                PointItem("Unrealistic Assumptions (Micro)", "Assumes pure competition and full employment, which rarely exist in real markets."),
                PointItem("Fallacy of Composition (Macro)", "What holds true for one individual may fail for the whole economy.", "One person saving more builds wealth; everyone saving excessively can reduce total demand."),
                PointItem("Misleading Averages (Macro)", "National averages hide income inequality and regional disparities across states."),
                PointItem("Ignores Non-Economic Factors (Both)", "Does not fully capture social customs, politics, or psychological shocks.")
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_1_micro_macro",
                    chapterId = 1,
                    title = "Microeconomics vs Macroeconomics",
                    leftHeader = "Microeconomics",
                    rightHeader = "Macroeconomics",
                    rows = listOf(
                        Triple("Meaning", "Studies individual economic units (consumer, firm, product price).", "Studies the entire economy through aggregates and averages."),
                        Triple("Greek Origin", "From 'Mikros' meaning small.", "From 'Makros' meaning large."),
                        Triple("Method", "Uses Slicing Method.", "Uses Lumping Method."),
                        Triple("Equilibrium", "Based on Partial Equilibrium.", "Based on General Equilibrium."),
                        Triple("Core Theory", "Known as Price Theory.", "Known as Income and Employment Theory."),
                        Triple("Tools", "Individual demand and individual supply.", "Aggregate demand and aggregate supply."),
                        Triple("Scope", "Product pricing, factor pricing, economic welfare.", "National income, general price level, growth, distribution."),
                        Triple("Examples", "Individual income, single firm's output, price of rice.", "National income, inflation rate, total unemployment.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_1_pillars",
                    title = "Classification of Economics Branches",
                    caption = "Quick visual map linking concepts to Class 12 chapters",
                    headers = listOf("Branch", "Method", "Main Tools", "Class 12 Chapters"),
                    rows = listOf(
                        listOf("Microeconomics", "Slicing", "Individual Demand & Supply", "Ch 2 to Ch 6"),
                        listOf("Macroeconomics", "Lumping", "Aggregate Demand & Supply", "Ch 7 to Ch 11")
                    )
                )
            ),
            summaryPoints = listOf(
                "Ragnar Frisch coined the terms Microeconomics (Mikros) and Macroeconomics (Makros) in 1933.",
                "Microeconomics = individual units, slicing method, partial equilibrium, Price Theory.",
                "Macroeconomics = aggregates, lumping method, general equilibrium, Income & Employment Theory.",
                "Microeconomics assumes ceteris paribus, full employment, and perfect competition.",
                "Both branches are complementary and essential for effective business and public policy."
            ),
            keyTerms = listOf("Mikros", "Makros", "Slicing Method", "Lumping Method", "Ceteris Paribus", "Partial Equilibrium", "General Equilibrium", "Price Theory", "Income Theory", "Economic Welfare"),
            lastMinuteTips = listOf(
                "In 2-mark 'Distinguish' answers, always include at least 4 crisp paired points covering Meaning, Method, Equilibrium, and Theory Name.",
                "Remember the exact year 1933 (Ragnar Frisch) and 1936 (Keynes' General Theory) for objective MCQs.",
                "Do not confuse 'Product Pricing' (goods) with 'Factor Pricing' (land, labour, capital, enterprise)."
            )
        ),

        // ============================================================
        // MODULE 2: UTILITY ANALYSIS
        // ============================================================
        ChapterModule(
            id = 2,
            numberLabel = "CH 02",
            title = "Utility Analysis",
            shortTitle = "Utility Analysis",
            category = "Microeconomics",
            estimatedMinutes = 30,
            introWhatItTeaches = "Utility Analysis explains how consumers derive satisfaction from consuming goods and services. It introduces Total Utility (TU), Marginal Utility (MU), types of utility, and Alfred Marshall's foundational Law of Diminishing Marginal Utility (DMU).",
            introWhyItMatters = "The Law of DMU directly explains why the demand curve slopes downward and forms the backbone of progressive taxation, consumer choice, and pricing strategies. Utility schedules and TU/MU diagrams are frequently tested in board exams.",
            coreConceptsList = listOf(
                "Features of Utility (Relative, Subjective, Ethically Neutral, Differs from Usefulness)",
                "Six Types of Utility: Form, Place, Service, Knowledge, Possession, Time",
                "Total Utility (TU) and Marginal Utility (MU) relationship",
                "Point of Satiety and Disutility",
                "Law of Diminishing Marginal Utility (DMU) — Statement, Assumptions, Exceptions, Criticism"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c2_sec1",
                    title = "Concept and Features of Utility",
                    explanation = "Utility means the want-satisfying power of a commodity. It is NOT the same as usefulness or pleasure. For example, a cigarette has utility for a smoker because it satisfies a want, even though it harms health (not useful). Similarly, bitter medicine has utility for a patient even though it gives no pleasure. Utility is relative (varies with time and place) and subjective (varies from person to person).",
                    simpleTerms = "If someone wants a product enough to get satisfaction from it, that product has utility—whether or not it is good for them.",
                    practicalExample = "An umbrella has high utility during Mumbai's monsoon (time utility) and low utility in a desert (place utility). A stethoscope has utility for a doctor, not for a musician (subjective).",
                    keyPoints = listOf(
                        "Relative concept (depends on time and place).",
                        "Subjective concept (psychological, varies person to person).",
                        "Ethically neutral (no judgement of right vs wrong).",
                        "Differs from usefulness, pleasure, and satisfaction (utility is the cause; satisfaction is the end result).",
                        "Hypothetical measurement in 'utils' under cardinal approach.",
                        "Multi-purpose (e.g., electricity can light rooms, run fans, or cook food)."
                    )
                ),
                ConceptSection(
                    id = "c2_sec2",
                    title = "Six Types of Utility",
                    explanation = "Utility is created or increased whenever human effort makes a good more capable of satisfying wants. Economics identifies six primary types of utility based on how satisfaction is added: Form, Place, Service, Knowledge, Possession, and Time.",
                    simpleTerms = "Utility grows when you reshape a material, move it closer, teach someone how to use it, hand over ownership, provide personal service, or store it for later.",
                    practicalExample = "Wood turned into a chair = Form. Mangoes shipped from Ratnagiri to Pune = Place. Doctor treating a patient = Service. Learning to operate software = Knowledge. Buying books from a store = Possession. Storing grain for winter = Time.",
                    keyPoints = listOf(
                        "Form Utility: Changing shape/structure (cotton → cloth).",
                        "Place Utility: Transporting goods to where they are needed.",
                        "Service Utility: Personal services by professionals (teachers, lawyers, doctors).",
                        "Knowledge Utility: Knowing how to operate a gadget or tool.",
                        "Possession Utility: Transferring ownership from seller to buyer.",
                        "Time Utility: Storing goods during scarcity/different seasons (warehousing, blood banks)."
                    )
                ),
                ConceptSection(
                    id = "c2_sec3",
                    title = "Relationship Between Total Utility (TU) and Marginal Utility (MU)",
                    explanation = "Total Utility (TU) is the sum of utilities derived from all units consumed. Marginal Utility (MU) is the extra utility added by consuming one additional unit (MUₙ = TUₙ − TUₙ₋₁). As consumption rises continuously, each extra unit yields smaller satisfaction. Thus, TU increases at a diminishing rate while MU declines. At the Point of Satiety, MU = 0 and TU reaches its maximum. Beyond satiety, consuming more creates discomfort (disutility): MU turns negative and TU declines.",
                    simpleTerms = "Your first slice of pizza feels amazing (MU=10, TU=10). By slice 6 you are completely full (MU=0, TU=max). Slice 7 makes you feel uneasy (MU=-2, TU drops).",
                    practicalExample = "See the exact utility schedule and TU/MU curve in the Tables and Diagrams tabs.",
                    keyPoints = listOf(
                        "Initially: TU₁ = MU₁.",
                        "When MU is positive (+ve) and falling, TU rises at a diminishing rate.",
                        "When MU = 0, TU is maximum (Point of Satiety).",
                        "When MU is negative (-ve), TU starts falling (Disutility)."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_2_utility",
                    chapterId = 2,
                    term = "Utility",
                    definition = "The capacity or power of a commodity or service to satisfy a human want.",
                    simpleMeaning = "Want-satisfying power of any good or service.",
                    keywords = listOf("want-satisfying power", "commodity", "human want")
                ),
                DefinitionItem(
                    id = "def_2_tu",
                    chapterId = 2,
                    term = "Total Utility (TU)",
                    definition = "The aggregate sum of utilities derived by a consumer from consuming all successive units of a given commodity.",
                    simpleMeaning = "Total combined satisfaction from all units consumed.",
                    keywords = listOf("sum of utilities", "all units", "Σ MU")
                ),
                DefinitionItem(
                    id = "def_2_mu",
                    chapterId = 2,
                    term = "Marginal Utility (MU)",
                    definition = "The additional utility derived by a consumer from consuming one more (additional) unit of a commodity.",
                    simpleMeaning = "Extra satisfaction from the very next unit consumed.",
                    keywords = listOf("additional unit", "extra utility", "TUₙ − TUₙ₋₁")
                ),
                DefinitionItem(
                    id = "def_2_satiety",
                    chapterId = 2,
                    term = "Point of Satiety",
                    definition = "The stage of consumption where a want is fully satisfied, Total Utility reaches its maximum, and Marginal Utility becomes zero.",
                    simpleMeaning = "The exact point where you are completely full and don't want another unit.",
                    keywords = listOf("maximum TU", "zero MU", "fully satisfied")
                )
            ),
            features = listOf(
                PointItem("Relative Concept", "Utility changes according to time and place.", "Woollen jacket has more utility in winter than summer."),
                PointItem("Subjective Concept", "It is a psychological feeling differing from person to person.", "Books have more utility for a student than an illiterate person."),
                PointItem("Ethically Neutral", "Does not consider morality—harmful goods can still carry utility.", "Alcohol, tobacco."),
                PointItem("Differs from Usefulness", "Utility measures want satisfaction, not health benefit or goodness.", "Milk has both; junk food has utility but low usefulness."),
                PointItem("Differs from Pleasure", "Something can give utility without being enjoyable.", "Injections and medicines."),
                PointItem("Measurement is Hypothetical", "Satisfaction cannot be weighed physically; cardinal numbers (utils) are used theoretically.")
            ),
            advantages = listOf(
                PointItem("Basis of Law of Demand", "Explains why consumers buy more only when prices fall (as MU drops)."),
                PointItem("Helps Progressive Taxation", "Rich people have lower MU of money than poor people, justifying higher tax rates on high incomes."),
                PointItem("Guides Government Policy", "Helps policymakers promote essential goods and subsidize basic necessities."),
                PointItem("Paradox of Value Explained", "Explains why water (high TU, low MU) is cheap while diamonds (low TU, high MU) are expensive.")
            ),
            disadvantages = listOf(
                PointItem("Cardinal Measurement Unrealistic", "Satisfaction is subjective and cannot genuinely be counted as 10 or 20 utils."),
                PointItem("Assumes Constant MU of Money", "In reality, money's marginal utility rises when a consumer's remaining cash shrinks."),
                PointItem("Indivisible Goods Problem", "Cannot easily test DMU on durable goods bought singly like refrigerators or cars.")
            ),
            laws = listOf(
                EconomicLaw(
                    id = "law_dmu",
                    chapterId = 2,
                    title = "Law of Diminishing Marginal Utility (DMU)",
                    statement = "Propounded by Prof. Alfred Marshall: 'Other things remaining constant, the additional benefit which a person derives from a given increase in his stock of a thing diminishes with every increase in the stock that he already has.'",
                    assumptions = listOf(
                        "Rationality: Consumer aims to maximize total satisfaction.",
                        "Cardinal Measurement: Utility can be expressed numerically in utils.",
                        "Homogeneity: All units consumed are identical in size, taste, and quality.",
                        "Continuity: Units are consumed continuously without long time gaps.",
                        "Reasonability: Units are of a standard reasonable size (neither too tiny nor huge).",
                        "Constancy: Income, tastes, habits, and MU of money remain unchanged.",
                        "Divisibility: Commodity can be divided into small equal units.",
                        "Single Want: Commodity satisfies only one specific want during consumption."
                    ),
                    explanation = "As a consumer takes successive units of a homogeneous good continuously, the intensity of the want gradually decreases. Therefore, each additional unit yields less marginal utility than the previous unit until MU reaches zero (satiety) and then turns negative (disutility).",
                    exceptions = listOf(
                        "Hobbies (stamp/coin collection): Each rare addition may increase pleasure — violates homogeneity & continuity.",
                        "Miser: Every additional rupee seems to give greater greed/satisfaction — violates rationality.",
                        "Addictions (drunkard): Desire increases with intake — violates rationality.",
                        "Power: Politicians/leaders often crave more power — violates rationality.",
                        "Money: MU of money never becomes zero, though economists note its marginal utility does fall for the wealthy."
                    )
                )
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_2_tu_mu",
                    chapterId = 2,
                    title = "Total Utility (TU) vs Marginal Utility (MU)",
                    leftHeader = "Total Utility (TU)",
                    rightHeader = "Marginal Utility (MU)",
                    rows = listOf(
                        Triple("Meaning", "Sum of utility from all units consumed.", "Additional utility from one extra unit."),
                        Triple("Formula", "TUₙ = Σ MU", "MUₙ = TUₙ − TUₙ₋₁"),
                        Triple("Trend", "Increases at a diminishing rate, hits maximum, then falls.", "Continuously declines from first unit onward."),
                        Triple("Zero / Negative", "Never zero or negative during normal consumption.", "Can be positive, zero (at satiety), and negative."),
                        Triple("Determines", "Value in use (e.g., water).", "Value in exchange / price (e.g., diamonds).")
                    )
                ),
                DifferenceItem(
                    id = "diff_2_utility_use",
                    chapterId = 2,
                    title = "Utility vs Usefulness",
                    leftHeader = "Utility",
                    rightHeader = "Usefulness",
                    rows = listOf(
                        Triple("Meaning", "Power of a good to satisfy any want.", "Actual benefit or welfare value of a good."),
                        Triple("Ethics", "Ethically neutral.", "Always positive / beneficial."),
                        Triple("Example", "Cigarettes have utility for a smoker.", "Cigarettes have zero usefulness (harmful).")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_2_dmu",
                    title = "Utility Schedule (Law of DMU)",
                    caption = "Standard relationship showing diminishing MU, Point of Satiety at unit 6, and Disutility at unit 7",
                    headers = listOf("Units (X)", "TU (utils)", "MU (utils)", "Stage"),
                    rows = listOf(
                        listOf("1", "10", "10", "Initial (TU₁ = MU₁)"),
                        listOf("2", "18", "8", "TU ↑, MU ↓ (+ve)"),
                        listOf("3", "24", "6", "TU ↑, MU ↓ (+ve)"),
                        listOf("4", "28", "4", "TU ↑, MU ↓ (+ve)"),
                        listOf("5", "30", "2", "TU ↑ slowly, MU ↓"),
                        listOf("6", "30", "0", "Point of Satiety (Max TU)"),
                        listOf("7", "28", "−2", "Disutility (TU ↓)")
                    )
                )
            ),
            formulas = listOf(
                EconomicFormula(
                    id = "form_2_mu",
                    chapterId = 2,
                    title = "Marginal Utility Formula",
                    expression = "MUₙ = TUₙ − TUₙ₋₁",
                    symbols = listOf("MUₙ = Marginal utility of n-th unit", "TUₙ = Total utility of n units", "TUₙ₋₁ = Total utility of (n−1) units"),
                    whenToUse = "When TU values are given and MU must be calculated.",
                    commonMistake = "Remember MU₁ = TU₁ − 0 = TU₁."
                ),
                EconomicFormula(
                    id = "form_2_tu",
                    chapterId = 2,
                    title = "Total Utility Formula",
                    expression = "TUₙ = Σ MU = MU₁ + MU₂ + … + MUₙ",
                    symbols = listOf("Σ MU = Cumulative sum of marginal utilities"),
                    whenToUse = "When MU column is provided and TU column must be completed.",
                    commonMistake = "Forgetting to subtract negative MU when adding the disutility row."
                )
            ),
            summaryPoints = listOf(
                "Utility is the want-satisfying power of a commodity—subjective, relative, and ethically neutral.",
                "Six types: Form, Place, Service, Knowledge, Possession, and Time utility.",
                "MU declines continuously; at satiety MU = 0 and TU is maximum; beyond satiety MU < 0 and TU falls.",
                "True exceptions to DMU are mostly theoretical because they violate core assumptions like rationality or homogeneity.",
                "Paradox of Value: Water has high TU/low MU (cheap); Diamonds have low TU/high MU (expensive)."
            ),
            keyTerms = listOf("Utils", "Cardinal Approach", "Total Utility", "Marginal Utility", "Point of Satiety", "Disutility", "Form Utility", "Time Utility", "Place Utility", "Paradox of Value"),
            lastMinuteTips = listOf(
                "When explaining DMU exceptions, always write one line noting WHICH assumption is violated (e.g., Hobbies violate homogeneity & continuity).",
                "On your TU/MU diagram, clearly draw MU cutting the X-axis at unit 6 directly below the peak of TU."
            )
        ),

        // ============================================================
        // MODULE 3: DEMAND ANALYSIS
        // ============================================================
        ChapterModule(
            id = 3,
            numberLabel = "CH 03",
            title = "Demand Analysis",
            shortTitle = "Demand Analysis",
            category = "Microeconomics",
            estimatedMinutes = 35,
            introWhatItTeaches = "Demand Analysis moves from consumer psychology (utility) to actual market behaviour. It distinguishes Desire from Demand, explains determinants and types of demand, proves Alfred Marshall's Law of Demand, and separates Variations (price-driven movements) from Changes (non-price shifts).",
            introWhyItMatters = "Demand is one of the highest-weightage chapters in HSC Economics. Mastering the difference between Expansion/Contraction vs Increase/Decrease and knowing the exact exceptions to the Law of Demand reliably unlocks full marks on 4- and 6-mark board answers.",
            coreConceptsList = listOf(
                "Demand = Desire + Willingness to Pay + Ability to Pay",
                "Individual Demand vs Market Demand (horizontal summation)",
                "5 Types of Demand: Direct, Indirect, Complementary/Joint, Composite, Competitive",
                "Determinants of Demand (Price, Income, Substitutes, Complements, Population, Tastes, Taxation)",
                "Law of Demand: Statement, Schedule, Curve, Reasons for downward slope, Assumptions & Exceptions",
                "Variations in Demand (Expansion/Contraction) vs Changes in Demand (Increase/Decrease)"
            ),
            conceptSections = listOf(
                ConceptSection(
                    id = "c3_sec1",
                    title = "Meaning: Desire vs Effective Demand",
                    explanation = "In everyday speech people confuse desire with demand. In Economics, Demand requires three essentials simultaneously: (1) Desire for a commodity, (2) Ability to pay (purchasing power), and (3) Willingness to spend money at a given price and time. Without all three, it remains merely a wish or desire.",
                    simpleTerms = "Wanting a sports car is a desire. Having the money to buy it AND being ready to spend it today at the showroom price is Demand.",
                    practicalExample = "A poor person wishing for a car lacks ability to pay (desire only). A wealthy miser refusing to buy a car lacks willingness to pay (desire only). A student buying a ₹40 notebook today represents effective demand.",
                    keyPoints = listOf(
                        "Always tied to a specific Price and a specific Period of Time.",
                        "Demand = Desire + Ability to Pay + Willingness to Spend."
                    )
                ),
                ConceptSection(
                    id = "c3_sec2",
                    title = "Five Types of Demand",
                    explanation = "Commodities can be demanded in distinct economic relationships: Direct Demand (finished consumer goods like food/clothes), Indirect/Derived Demand (factors of production like labour or machinery needed to make final goods), Complementary/Joint Demand (two goods consumed together like car & petrol, pen & ink), Composite Demand (one good with multiple uses like electricity or milk), and Competitive Demand (substitutes competing for the same want like tea & coffee).",
                    simpleTerms = "Ask how goods connect: consumed directly, used to make something else, bought as a pair, used for many jobs, or competing as substitutes.",
                    practicalExample = "Milk has Composite Demand (used for tea, curd, sweets, cheese). Labour in a shoe factory has Derived Demand because consumers actually want shoes.",
                    keyPoints = listOf(
                        "Direct: Final consumption goods.",
                        "Derived/Indirect: Factors of production.",
                        "Joint/Complementary: Car + Fuel; Mobile + SIM card.",
                        "Composite: Electricity, Coal, Milk.",
                        "Competitive: Tea vs Coffee; Sugar vs Jaggery."
                    )
                ),
                ConceptSection(
                    id = "c3_sec3",
                    title = "Why Does the Demand Curve Slope Downward?",
                    explanation = "Several economic forces cause quantity demanded to rise when price falls: (1) Law of DMU — consumers pay lower prices for additional units that give lower marginal utility; (2) Income Effect — a price drop raises the consumer's real purchasing power; (3) Substitution Effect — the cheaper good attracts buyers switching away from costlier substitutes; (4) Multi-purpose Uses — goods like electricity or milk get used for less urgent tasks when cheaper; (5) New Consumers — lower prices bring previously priced-out buyers into the market.",
                    simpleTerms = "When mangoes drop from ₹200/kg to ₹80/kg, existing buyers eat more, switch away from apples, feel richer, and new families start buying too.",
                    practicalExample = "When smartphone data plans fell sharply in India, millions of first-time users joined the market (New Consumers Effect).",
                    keyPoints = listOf(
                        "Law of Diminishing Marginal Utility (DMU).",
                        "Income Effect (higher real income when price falls).",
                        "Substitution Effect (cheaper relative price).",
                        "Multi-purpose uses & entry of new consumers."
                    )
                ),
                ConceptSection(
                    id = "c3_sec4",
                    title = "Variations vs Changes in Demand",
                    explanation = "This distinction is critical for board exams. When ONLY the commodity's own price changes (other factors fixed), we see a MOVEMENT along the same demand curve: Expansion (price falls, quantity rises, downward movement) or Contraction (price rises, quantity falls, upward movement). When non-price factors change (income, population, taste, substitutes) while OWN price stays constant, the ENTIRE demand curve shifts: Increase in Demand (rightward shift) or Decrease in Demand (leftward shift).",
                    simpleTerms = "Own price change = slide along the SAME curve (Variation). Income/taste/population change = draw a NEW shifted curve (Change).",
                    practicalExample = "A 20% discount sale on jeans causes Expansion along the same curve. A sudden viral fashion trend increasing demand at the SAME price causes a rightward Shift (Increase in Demand).",
                    keyPoints = listOf(
                        "Expansion = Price ↓ → Qd ↑ (downward movement along DD).",
                        "Contraction = Price ↑ → Qd ↓ (upward movement along DD).",
                        "Increase = Price same → Qd ↑ (rightward shift to D₁D₁).",
                        "Decrease = Price same → Qd ↓ (leftward shift to D₂D₂)."
                    )
                )
            ),
            definitions = listOf(
                DefinitionItem(
                    id = "def_3_demand",
                    chapterId = 3,
                    term = "Demand",
                    definition = "According to Benham: 'The demand for anything at a given price is the amount of it which will be bought per unit of time at that price.'",
                    simpleMeaning = "Exact quantity backed by desire, ability, and willingness to buy at a given price and time.",
                    keywords = listOf("given price", "unit of time", "willingness", "ability to pay")
                ),
                DefinitionItem(
                    id = "def_3_ind_demand",
                    chapterId = 3,
                    term = "Individual Demand",
                    definition = "The quantity of a commodity demanded by a single consumer at various given prices during a specific period of time.",
                    simpleMeaning = "Demand schedule of one buyer only.",
                    keywords = listOf("single consumer", "given price", "period of time")
                ),
                DefinitionItem(
                    id = "def_3_mkt_demand",
                    chapterId = 3,
                    term = "Market Demand",
                    definition = "The total quantity of a commodity demanded by all consumers in the market at various given prices during a specific period of time.",
                    simpleMeaning = "Sum of all individual buyers' demands at each price.",
                    keywords = listOf("all consumers", "total quantity", "horizontal summation")
                ),
                DefinitionItem(
                    id = "def_3_giffen",
                    chapterId = 3,
                    term = "Giffen's Paradox",
                    definition = "An exception to the law of demand where a fall in the price of certain inferior staple goods leads to a fall in their quantity demanded because consumers shift real-income savings toward superior goods.",
                    simpleMeaning = "When a cheap staple like bajra gets cheaper, poor families spend the saved money on better food like rice/wheat instead.",
                    keywords = listOf("Sir Robert Giffen", "inferior goods", "direct relationship")
                )
            ),
            features = listOf(
                PointItem("Price & Time Specificity", "Demand statements are meaningless without stating price and time window."),
                PointItem("Inverse Function of Price", "Dx = f(Px) — as price rises, quantity demanded generally falls."),
                PointItem("Relative Concept", "Changes dynamically across income levels, seasons, and consumer habits."),
                PointItem("Flow Concept", "Measured over a period of time (per day, week, or month), not at a single instant.")
            ),
            laws = listOf(
                EconomicLaw(
                    id = "law_demand",
                    chapterId = 3,
                    title = "Law of Demand",
                    statement = "Propounded by Prof. Alfred Marshall: 'Other things being equal, higher the price of a commodity, smaller is the quantity demanded and lower the price of a commodity, larger is the quantity demanded.' Symbolically: Dx = f(Px).",
                    assumptions = listOf(
                        "Constant Income level of the consumer.",
                        "No change in Size and Composition of Population.",
                        "Prices of Substitute Goods remain constant.",
                        "Prices of Complementary Goods remain constant.",
                        "No Expectations about future price changes.",
                        "Tastes, habits, preferences, and fashions remain unchanged.",
                        "No change in Taxation policy."
                    ),
                    explanation = "When price falls from ₹50 to ₹10, quantity demanded rises from 1 kg to 5 kg, showing an inverse functional relationship. Plotting these pairs produces a downward-sloping demand curve DD from left to right.",
                    exceptions = listOf(
                        "Giffen's Paradox (Sir Robert Giffen): Inferior staple goods like bread/bajra where price drop lowers demand.",
                        "Prestige Goods (Veblen Goods): Diamonds, luxury cars, antiques valued for status—higher price raises demand.",
                        "Speculation: Expectations of further price increases cause buyers to buy more immediately despite rising prices (stocks).",
                        "Price Illusion: Consumers wrongly assume higher-priced branded products always have better quality.",
                        "Ignorance: Uninformed buyers sometimes buy more at higher prices.",
                        "Habitual Goods: Addictive or deeply habitual items like tea or tobacco show little drop in demand despite price rises."
                    )
                )
            ),
            differences = listOf(
                DifferenceItem(
                    id = "diff_3_var_chg",
                    chapterId = 3,
                    title = "Variation in Demand vs Change in Demand",
                    leftHeader = "Variation in Demand",
                    rightHeader = "Change in Demand",
                    rows = listOf(
                        Triple("Cause", "Change in own price ONLY (other factors constant).", "Change in non-price factors (own price constant)."),
                        Triple("Types", "Expansion and Contraction.", "Increase and Decrease."),
                        Triple("Graph Effect", "Movement along the SAME demand curve DD.", "Shift of entire demand curve (rightward/leftward)."),
                        Triple("Assumption", "Ceteris paribus holds.", "Other factors change while price stays fixed.")
                    )
                ),
                DifferenceItem(
                    id = "diff_3_exp_inc",
                    chapterId = 3,
                    title = "Expansion of Demand vs Increase in Demand",
                    leftHeader = "Expansion of Demand",
                    rightHeader = "Increase in Demand",
                    rows = listOf(
                        Triple("Cause", "Fall in commodity's own price.", "Favourable change in income, taste, population, etc."),
                        Triple("Price", "Own price falls.", "Own price remains constant."),
                        Triple("Movement/Shift", "Downward movement along same curve.", "Rightward shift of curve to D₁D₁.")
                    )
                ),
                DifferenceItem(
                    id = "diff_3_con_dec",
                    chapterId = 3,
                    title = "Contraction of Demand vs Decrease in Demand",
                    leftHeader = "Contraction of Demand",
                    rightHeader = "Decrease in Demand",
                    rows = listOf(
                        Triple("Cause", "Rise in commodity's own price.", "Unfavourable change in non-price factors."),
                        Triple("Price", "Own price rises.", "Own price remains constant."),
                        Triple("Movement/Shift", "Upward movement along same curve.", "Leftward shift of curve to D₂D₂.")
                    )
                ),
                DifferenceItem(
                    id = "diff_3_desire_dem",
                    chapterId = 3,
                    title = "Desire vs Demand",
                    leftHeader = "Desire",
                    rightHeader = "Demand",
                    rows = listOf(
                        Triple("Meaning", "Mere wish to have something.", "Desire backed by ability & willingness to pay."),
                        Triple("Price/Time", "Not linked to price or time.", "Always tied to a given price and time.")
                    )
                )
            ),
            schedules = listOf(
                DataSchedule(
                    id = "sch_3_ind_demand",
                    title = "Individual Demand Schedule",
                    caption = "Inverse relationship between price per kg and quantity demanded",
                    headers = listOf("Price (₹/kg)", "Quantity Demanded (kg)"),
                    rows = listOf(
                        listOf("50", "1"),
                        listOf("40", "2"),
                        listOf("30", "3"),
                        listOf("20", "4"),
                        listOf("10", "5")
                    )
                ),
                DataSchedule(
                    id = "sch_3_mkt_demand",
                    title = "Market Demand Schedule (A + B + C)",
                    caption = "Horizontal summation across three buyers in the market",
                    headers = listOf("Price (₹)", "Buyer A", "Buyer B", "Buyer C", "Market Demand"),
                    rows = listOf(
                        listOf("10", "5", "10", "15", "30"),
                        listOf("8", "10", "15", "20", "45"),
                        listOf("6", "15", "20", "25", "60"),
                        listOf("4", "20", "25", "30", "75"),
                        listOf("2", "25", "30", "35", "90")
                    )
                )
            ),
            summaryPoints = listOf(
                "Demand = Desire + Ability to Pay + Willingness to Spend at a specific price & time.",
                "5 types: Direct, Derived (Indirect), Joint (Complementary), Composite, Competitive.",
                "Law of Demand states an inverse price–quantity relationship (ceteris paribus).",
                "Exceptional upward-sloping demand curve occurs in Giffen goods, Prestige goods, Speculation, Price Illusion, and Ignorance.",
                "Own price change → Variation (movement along DD). Other factor change → Change (shift of DD)."
            ),
            keyTerms = listOf("Effective Demand", "Derived Demand", "Complementary Goods", "Composite Demand", "Giffen's Paradox", "Veblen Goods", "Income Effect", "Substitution Effect", "Expansion", "Contraction"),
            lastMinuteTips = listOf(
                "Never write 'demand curve goes up' for Increase in Demand — always write 'shifts to the RIGHT from DD to D₁D₁'.",
                "In exceptional demand answers, clearly state that the curve slopes UPWARD from left to right."
            )
        )
    )
}
