package com.example.data.model

data class ConceptSection(
    val id: String,
    val title: String,
    val explanation: String,
    val simpleTerms: String,
    val practicalExample: String,
    val keyPoints: List<String> = emptyList()
)

data class DefinitionItem(
    val id: String,
    val chapterId: Int,
    val term: String,
    val definition: String,
    val simpleMeaning: String,
    val keywords: List<String>
)

data class PointItem(
    val title: String,
    val detail: String,
    val example: String = ""
)

data class DifferenceItem(
    val id: String,
    val chapterId: Int,
    val title: String,
    val leftHeader: String,
    val rightHeader: String,
    val rows: List<Triple<String, String, String>> // Point basis, Left, Right
)

data class EconomicLaw(
    val id: String,
    val chapterId: Int,
    val title: String,
    val statement: String,
    val assumptions: List<String>,
    val explanation: String,
    val exceptions: List<String>
)

data class DataSchedule(
    val id: String,
    val title: String,
    val caption: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class EconomicFormula(
    val id: String,
    val chapterId: Int,
    val title: String,
    val expression: String,
    val symbols: List<String>,
    val whenToUse: String,
    val commonMistake: String
)

enum class DiagramType {
    UTILITY_TU_MU,
    DEMAND_CURVE,
    MARKET_DEMAND,
    VARIATION_DEMAND,
    CHANGE_DEMAND,
    ELASTICITY_TYPES,
    GEOMETRIC_ELASTICITY,
    SUPPLY_CURVE,
    LABOUR_SUPPLY_EXCEPTION,
    VARIATION_CHANGE_SUPPLY,
    MARKET_EQUILIBRIUM,
    PERFECT_COMPETITION_AR_MR,
    MONOPOLY_AR_MR,
    CIRCULAR_FLOW,
    PUBLIC_BUDGET_BARS,
    FOREIGN_TRADE_BALANCE
}

data class EconomicDiagram(
    val id: String,
    val chapterId: Int,
    val title: String,
    val subtitle: String,
    val xAxisLabel: String,
    val yAxisLabel: String,
    val explanation: String,
    val keyTakeaway: String,
    val type: DiagramType
)

data class ChapterModule(
    val id: Int,
    val numberLabel: String,
    val title: String,
    val shortTitle: String,
    val category: String,
    val estimatedMinutes: Int,
    val introWhatItTeaches: String,
    val introWhyItMatters: String,
    val coreConceptsList: List<String>,
    val conceptSections: List<ConceptSection>,
    val definitions: List<DefinitionItem>,
    val features: List<PointItem>,
    val prosTitle: String = "Importance & Advantages",
    val advantages: List<PointItem> = emptyList(),
    val consTitle: String = "Limitations & Disadvantages",
    val disadvantages: List<PointItem> = emptyList(),
    val differences: List<DifferenceItem> = emptyList(),
    val laws: List<EconomicLaw> = emptyList(),
    val schedules: List<DataSchedule> = emptyList(),
    val formulas: List<EconomicFormula> = emptyList(),
    val summaryPoints: List<String>,
    val keyTerms: List<String>,
    val lastMinuteTips: List<String>
)

data class BoardAnswer(
    val id: String,
    val chapterId: Int,
    val marks: Int, // 1, 2, 3, 4, or 6
    val question: String,
    val answerType: String, // e.g. "State with reason", "Explain in detail", "Distinguish"
    val modelAnswer: String,
    val scoringKeywords: List<String>,
    val examinerTip: String
)

data class NumericalPracticeItem(
    val question: String,
    val solutionSteps: List<String>,
    val answer: String
)

data class NumericalProblem(
    val id: String,
    val chapterId: Int,
    val category: String,
    val title: String,
    val formula: String,
    val symbols: List<String>,
    val whenToUse: String,
    val solvedPrompt: String,
    val givenData: List<String>,
    val calculationSteps: List<String>,
    val finalAnswer: String,
    val commonMistake: String,
    val practiceItems: List<NumericalPracticeItem>
)

enum class QuestionType(val label: String) {
    MCQ("Multiple Choice"),
    TRUE_FALSE("True / False"),
    FILL_BLANK("Fill in Blank"),
    IDENTIFY_CONCEPT("Identify Concept"),
    MATCH_PAIR("Match the Pair"),
    APPLICATION("Application"),
    SHORT_ANSWER("Short Answer")
}

data class QuizQuestion(
    val id: String,
    val chapterId: Int,
    val type: QuestionType,
    val prompt: String,
    val options: List<String>, // empty for self-checked SHORT_ANSWER
    val correctAnswer: String,
    val explanation: String,
    val matchPairs: List<Pair<String, String>> = emptyList()
)

enum class SearchResultKind(val label: String) {
    CHAPTER("Chapter"),
    CONCEPT("Concept"),
    DEFINITION("Definition"),
    FORMULA("Formula"),
    BOARD_QA("Board Answer"),
    QUESTION("Practice Q"),
    DIFFERENCE("Difference"),
    DIAGRAM("Diagram")
}

data class SearchResultItem(
    val id: String,
    val kind: SearchResultKind,
    val chapterId: Int,
    val title: String,
    val subtitle: String,
    val snippet: String
)

enum class BookmarkType(val label: String) {
    CHAPTER("Chapter"),
    DEFINITION("Definition"),
    FORMULA("Formula"),
    BOARD_QA("Board Q&A"),
    DIFFERENCE("Difference"),
    DIAGRAM("Diagram"),
    NUMERICAL("Numerical")
}
