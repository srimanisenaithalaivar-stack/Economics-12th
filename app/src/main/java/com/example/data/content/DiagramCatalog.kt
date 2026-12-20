package com.example.data.content

import com.example.data.model.DiagramType
import com.example.data.model.EconomicDiagram

object DiagramCatalog {
    val allDiagrams: List<EconomicDiagram> = listOf(
        EconomicDiagram(
            id = "diag_utility_tu_mu",
            chapterId = 2,
            title = "Total Utility (TU) and Marginal Utility (MU) Curves",
            subtitle = "Relationship illustrating the Law of Diminishing Marginal Utility",
            xAxisLabel = "Units of Commodity Consumed (X)",
            yAxisLabel = "Utility in Utils (Y)",
            explanation = "TU rises rapidly at first, increases at a diminishing rate, reaches its maximum at the 6th unit (point of satiety), and then declines. Simultaneously, MU slopes downward continuously, equals zero when TU is maximum, and turns negative when TU begins to fall.",
            keyTakeaway = "Zero MU marks the exact Point of Satiety where TU is maximum.",
            type = DiagramType.UTILITY_TU_MU
        ),
        EconomicDiagram(
            id = "diag_demand_curve",
            chapterId = 3,
            title = "Individual Demand Curve (DD)",
            subtitle = "Inverse relationship between price and quantity demanded",
            xAxisLabel = "Quantity Demanded in Kg (X)",
            yAxisLabel = "Price per Kg in ₹ (Y)",
            explanation = "Curve DD slopes downward from left to right because a rational consumer demands more units when the price falls and fewer units when the price rises, keeping other factors constant (ceteris paribus).",
            keyTakeaway = "Downward slope reflects the inverse price–demand relationship.",
            type = DiagramType.DEMAND_CURVE
        ),
        EconomicDiagram(
            id = "diag_market_demand",
            chapterId = 3,
            title = "Horizontal Summation: Market Demand Curve",
            subtitle = "Combining individual demand schedules of Consumers A, B and Market",
            xAxisLabel = "Quantity Demanded (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "At every given price level, total market demand equals the sum of quantities demanded by all individual buyers in the market. Thus, the market demand curve Dm lies farther to the right and is flatter than individual curves Da and Db.",
            keyTakeaway = "Market Demand = Consumer A Demand + Consumer B Demand at each price.",
            type = DiagramType.MARKET_DEMAND
        ),
        EconomicDiagram(
            id = "diag_variation_demand",
            chapterId = 3,
            title = "Expansion and Contraction of Demand",
            subtitle = "Movement along the SAME demand curve due to price change alone",
            xAxisLabel = "Quantity Demanded (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "When price falls from P to P₁, quantity moves down along DD from point a to b (Expansion). When price rises from P to P₂, quantity moves up along DD from point a to c (Contraction). Other determinants remain constant.",
            keyTakeaway = "Price changes cause movement along DD, never a shift of the curve.",
            type = DiagramType.VARIATION_DEMAND
        ),
        EconomicDiagram(
            id = "diag_change_demand",
            chapterId = 3,
            title = "Increase and Decrease in Demand",
            subtitle = "Shift of the entire demand curve due to non-price factors",
            xAxisLabel = "Quantity Demanded (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "At the same price P, a rightward shift from DD to D₁D₁ represents an Increase in Demand (e.g., higher income or favourable taste). A leftward shift from DD to D₂D₂ represents a Decrease in Demand (e.g., fall in income).",
            keyTakeaway = "Non-price factors shift DD rightward (increase) or leftward (decrease).",
            type = DiagramType.CHANGE_DEMAND
        ),
        EconomicDiagram(
            id = "diag_elasticity_types",
            chapterId = 4,
            title = "Five Types of Price Elasticity of Demand",
            subtitle = "Comparing slope and responsiveness across Ed = 0, ∞, 1, >1, <1",
            xAxisLabel = "Quantity Demanded (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "Perfectly inelastic (Ed = 0) is a vertical line; perfectly elastic (Ed = ∞) is horizontal; unitary elastic (Ed = 1) is a rectangular hyperbola; relatively elastic (Ed > 1) is flatter; relatively inelastic (Ed < 1) is steeper.",
            keyTakeaway = "Flatter the demand curve, higher the price elasticity of demand.",
            type = DiagramType.ELASTICITY_TYPES
        ),
        EconomicDiagram(
            id = "diag_geometric_elasticity",
            chapterId = 4,
            title = "Geometric (Point) Method on a Linear Demand Curve",
            subtitle = "Formula: Ed = Lower Segment / Upper Segment",
            xAxisLabel = "Quantity Demanded (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "On linear demand curve AB, midpoint P gives Ed = PB/PA = 1. Upper half point P₂ gives Ed > 1, lower half point P₁ gives Ed < 1, Y-intercept A gives Ed = ∞, and X-intercept B gives Ed = 0.",
            keyTakeaway = "Elasticity varies continuously along a straight-line demand curve.",
            type = DiagramType.GEOMETRIC_ELASTICITY
        ),
        EconomicDiagram(
            id = "diag_supply_curve",
            chapterId = 5,
            title = "Individual Supply Curve (SS)",
            subtitle = "Direct relationship between price and quantity supplied",
            xAxisLabel = "Quantity Supplied in Kg (X)",
            yAxisLabel = "Price per Kg in ₹ (Y)",
            explanation = "Curve SS slopes upward from left to right. Higher market prices increase profit incentives, encouraging producers to offer a larger quantity for sale, assuming technology and input costs remain constant.",
            keyTakeaway = "Upward slope reflects the direct price–supply relationship.",
            type = DiagramType.SUPPLY_CURVE
        ),
        EconomicDiagram(
            id = "diag_labour_exception",
            chapterId = 5,
            title = "Backward Bending Supply Curve of Labour",
            subtitle = "Primary textbook exception to the Law of Supply",
            xAxisLabel = "Hours of Labour Supplied (X)",
            yAxisLabel = "Wage Rate per Hour in ₹ (Y)",
            explanation = "As wages initially rise from W₁ to W₂, workers supply more hours (S to A). Beyond a comfortable income target (above W₂), workers prefer extra leisure over extra pay, causing labour hours supplied to fall as wages reach W₃.",
            keyTakeaway = "At very high wages, workers substitute leisure for work hours.",
            type = DiagramType.LABOUR_SUPPLY_EXCEPTION
        ),
        EconomicDiagram(
            id = "diag_var_change_supply",
            chapterId = 5,
            title = "Variations vs Changes in Supply",
            subtitle = "Upward expansion along SS vs rightward shift from SS to S₁S₁",
            xAxisLabel = "Quantity Supplied (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "Price-driven expansion moves upward along the original curve SS from a to b. Non-price improvements like better technology or lower raw material costs shift the entire supply curve rightward to S₁S₁ at the same price.",
            keyTakeaway = "Distinguish movement along SS (price) from shift of SS (other factors).",
            type = DiagramType.VARIATION_CHANGE_SUPPLY
        ),
        EconomicDiagram(
            id = "diag_equilibrium",
            chapterId = 6,
            title = "Market Equilibrium Under Perfect Competition",
            subtitle = "Price determination where Market Demand equals Market Supply",
            xAxisLabel = "Quantity Demanded & Supplied (X)",
            yAxisLabel = "Price in ₹ (Y)",
            explanation = "Equilibrium point E is achieved where DD intersects SS at equilibrium price P* and quantity Q*. Above P*, excess supply pushes price down. Below P*, excess demand pushes price up toward E.",
            keyTakeaway = "Neither shortage nor surplus exists at equilibrium price P*.",
            type = DiagramType.MARKET_EQUILIBRIUM
        ),
        EconomicDiagram(
            id = "diag_perfect_ar_mr",
            chapterId = 6,
            title = "AR, MR and Price Line in Perfect Competition",
            subtitle = "Price taker firm facing a perfectly elastic horizontal demand curve",
            xAxisLabel = "Output Sold (X)",
            yAxisLabel = "Price, AR & MR in ₹ (Y)",
            explanation = "Because every unit is sold at the uniform market price set by the industry, Average Revenue (AR) equals Marginal Revenue (MR) and equals Price (P), producing a horizontal line parallel to the X-axis.",
            keyTakeaway = "Under perfect competition: Price = AR = MR.",
            type = DiagramType.PERFECT_COMPETITION_AR_MR
        ),
        EconomicDiagram(
            id = "diag_monopoly_ar_mr",
            chapterId = 6,
            title = "AR and MR Curves Under Monopoly",
            subtitle = "Price maker firm must lower price to sell extra units",
            xAxisLabel = "Output Sold (X)",
            yAxisLabel = "Price, AR & MR in ₹ (Y)",
            explanation = "The monopolist's demand (AR) curve slopes downward from left to right. The MR curve also slopes downward but lies below AR (with twice the slope) because price cuts apply to all preceding units sold as well.",
            keyTakeaway = "In monopoly, AR > MR and both curves slope downward.",
            type = DiagramType.MONOPOLY_AR_MR
        ),
        EconomicDiagram(
            id = "diag_circular_flow",
            chapterId = 8,
            title = "Two-Sector Circular Flow of National Income",
            subtitle = "Real flow of goods/services and Money flow of income/expenditure",
            xAxisLabel = "Households & Business Firms Interaction",
            yAxisLabel = "Flow Direction",
            explanation = "Households supply factors of production (Land, Labour, Capital, Enterprise) to Firms and receive factor payments (Rent, Wages, Interest, Profit). Households spend this income on goods and services produced by Firms.",
            keyTakeaway = "National Income = National Output = National Expenditure.",
            type = DiagramType.CIRCULAR_FLOW
        ),
        EconomicDiagram(
            id = "diag_public_budget",
            chapterId = 9,
            title = "Government Budget Structure: Receipts vs Expenditure",
            subtitle = "Revenue Account vs Capital Account framework",
            xAxisLabel = "Budget Components",
            yAxisLabel = "Illustrative Share (%)",
            explanation = "Compares how Revenue Receipts (Tax + Non-Tax) and Capital Receipts (Borrowings, Disinvestment) finance Revenue Expenditure (recurring salaries, interest, subsidies) and Capital Expenditure (highways, infrastructure, assets).",
            keyTakeaway = "Fiscal Deficit arises when Total Expenditure exceeds Total Receipts excluding borrowings.",
            type = DiagramType.PUBLIC_BUDGET_BARS
        ),
        EconomicDiagram(
            id = "diag_foreign_trade",
            chapterId = 11,
            title = "Balance of Trade: Exports (X) vs Imports (M)",
            subtitle = "Illustrative Surplus, Balanced and Deficit Merchandise Positions",
            xAxisLabel = "Trade Scenarios",
            yAxisLabel = "Trade Value (Relative Index)",
            explanation = "Shows the three conditions of Balance of Trade (BOT = X − M): Favourable Surplus (X > M), Balanced Trade (X = M), and Unfavourable Deficit (X < M). Historically, India often records a merchandise deficit due to crude oil and gold imports.",
            keyTakeaway = "Balance of Trade covers only visible goods; Balance of Payments covers all transactions.",
            type = DiagramType.FOREIGN_TRADE_BALANCE
        )
    )

    fun diagramsForChapter(chapterId: Int): List<EconomicDiagram> =
        allDiagrams.filter { it.chapterId == chapterId }
}
