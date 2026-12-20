package com.example.data.content

import com.example.data.model.BoardAnswer
import com.example.data.model.ChapterModule
import com.example.data.model.DefinitionItem
import com.example.data.model.DifferenceItem
import com.example.data.model.EconomicDiagram
import com.example.data.model.EconomicFormula
import com.example.data.model.NumericalProblem
import com.example.data.model.QuizQuestion
import com.example.data.model.SearchResultItem
import com.example.data.model.SearchResultKind

object ContentRepository {
    val allChapters: List<ChapterModule> by lazy {
        ChaptersPart1.chapters + ChaptersPart2.chapters + ChaptersPart3.chapters + ChaptersPart4.chapters
    }

    val allDiagrams: List<EconomicDiagram> get() = DiagramCatalog.allDiagrams
    val allNumericals: List<NumericalProblem> get() = NumericalBank.allNumericals
    val allBoardAnswers: List<BoardAnswer> get() = BoardAnswersBank.allAnswers

    val allQuizQuestions: List<QuizQuestion> by lazy {
        QuizBankPart1.questions + QuizBankPart2.questions
    }

    val allDefinitions: List<DefinitionItem> by lazy {
        allChapters.flatMap { it.definitions }
    }

    val allDifferences: List<DifferenceItem> by lazy {
        allChapters.flatMap { it.differences }
    }

    val allFormulas: List<EconomicFormula> by lazy {
        allChapters.flatMap { it.formulas }
    }

    fun chapterById(id: Int): ChapterModule =
        allChapters.firstOrNull { it.id == id } ?: allChapters.first()

    fun quizForChapter(chapterId: Int): List<QuizQuestion> =
        allQuizQuestions.filter { it.chapterId == chapterId }

    fun questionById(questionId: String): QuizQuestion? =
        allQuizQuestions.firstOrNull { it.id == questionId }

    fun boardAnswersForChapter(chapterId: Int): List<BoardAnswer> =
        allBoardAnswers.filter { it.chapterId == chapterId }

    fun diagramsForChapter(chapterId: Int): List<EconomicDiagram> =
        allDiagrams.filter { it.chapterId == chapterId }

    fun searchOffline(query: String, filter: SearchResultKind? = null): List<SearchResultItem> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()

        val results = mutableListOf<SearchResultItem>()

        if (filter == null || filter == SearchResultKind.CHAPTER) {
            allChapters.forEach { ch ->
                if (ch.title.lowercase().contains(q) ||
                    ch.introWhatItTeaches.lowercase().contains(q) ||
                    ch.keyTerms.any { it.lowercase().contains(q) }
                ) {
                    results.add(
                        SearchResultItem(
                            id = "ch_${ch.id}",
                            kind = SearchResultKind.CHAPTER,
                            chapterId = ch.id,
                            title = "${ch.numberLabel}: ${ch.title}",
                            subtitle = ch.category,
                            snippet = ch.introWhatItTeaches
                        )
                    )
                }
            }
        }

        if (filter == null || filter == SearchResultKind.DEFINITION) {
            allDefinitions.forEach { def ->
                if (def.term.lowercase().contains(q) ||
                    def.definition.lowercase().contains(q) ||
                    def.simpleMeaning.lowercase().contains(q)
                ) {
                    results.add(
                        SearchResultItem(
                            id = def.id,
                            kind = SearchResultKind.DEFINITION,
                            chapterId = def.chapterId,
                            title = def.term,
                            subtitle = "Chapter ${def.chapterId} · Definition",
                            snippet = def.definition
                        )
                    )
                }
            }
        }

        if (filter == null || filter == SearchResultKind.CONCEPT) {
            allChapters.forEach { ch ->
                ch.conceptSections.forEach { sec ->
                    if (sec.title.lowercase().contains(q) ||
                        sec.explanation.lowercase().contains(q) ||
                        sec.simpleTerms.lowercase().contains(q)
                    ) {
                        results.add(
                            SearchResultItem(
                                id = sec.id,
                                kind = SearchResultKind.CONCEPT,
                                chapterId = ch.id,
                                title = sec.title,
                                subtitle = "${ch.numberLabel} · Concept",
                                snippet = sec.simpleTerms
                            )
                        )
                    }
                }
            }
        }

        if (filter == null || filter == SearchResultKind.FORMULA) {
            allFormulas.forEach { f ->
                if (f.title.lowercase().contains(q) || f.expression.lowercase().contains(q) || f.whenToUse.lowercase().contains(q)) {
                    results.add(
                        SearchResultItem(
                            id = f.id,
                            kind = SearchResultKind.FORMULA,
                            chapterId = f.chapterId,
                            title = f.title,
                            subtitle = "Chapter ${f.chapterId} · Formula",
                            snippet = f.expression.replace("\n", " | ")
                        )
                    )
                }
            }
        }

        if (filter == null || filter == SearchResultKind.DIFFERENCE) {
            allDifferences.forEach { diff ->
                if (diff.title.lowercase().contains(q) ||
                    diff.leftHeader.lowercase().contains(q) ||
                    diff.rightHeader.lowercase().contains(q)
                ) {
                    results.add(
                        SearchResultItem(
                            id = diff.id,
                            kind = SearchResultKind.DIFFERENCE,
                            chapterId = diff.chapterId,
                            title = diff.title,
                            subtitle = "Chapter ${diff.chapterId} · Distinction",
                            snippet = "${diff.rows.size} key comparison points"
                        )
                    )
                }
            }
        }

        if (filter == null || filter == SearchResultKind.DIAGRAM) {
            allDiagrams.forEach { d ->
                if (d.title.lowercase().contains(q) || d.subtitle.lowercase().contains(q) || d.explanation.lowercase().contains(q)) {
                    results.add(
                        SearchResultItem(
                            id = d.id,
                            kind = SearchResultKind.DIAGRAM,
                            chapterId = d.chapterId,
                            title = d.title,
                            subtitle = "Chapter ${d.chapterId} · Diagram",
                            snippet = d.keyTakeaway
                        )
                    )
                }
            }
        }

        if (filter == null || filter == SearchResultKind.BOARD_QA) {
            allBoardAnswers.forEach { ba ->
                if (ba.question.lowercase().contains(q) ||
                    ba.modelAnswer.lowercase().contains(q) ||
                    ba.scoringKeywords.any { it.lowercase().contains(q) }
                ) {
                    results.add(
                        SearchResultItem(
                            id = ba.id,
                            kind = SearchResultKind.BOARD_QA,
                            chapterId = ba.chapterId,
                            title = ba.question,
                            subtitle = "Chapter ${ba.chapterId} · ${ba.marks}-Mark Answer",
                            snippet = ba.modelAnswer.replace("\n", " ")
                        )
                    )
                }
            }
        }

        if (filter == null || filter == SearchResultKind.QUESTION) {
            allQuizQuestions.forEach { quiz ->
                if (quiz.prompt.lowercase().contains(q) ||
                    quiz.correctAnswer.lowercase().contains(q) ||
                    quiz.explanation.lowercase().contains(q)
                ) {
                    results.add(
                        SearchResultItem(
                            id = quiz.id,
                            kind = SearchResultKind.QUESTION,
                            chapterId = quiz.chapterId,
                            title = quiz.prompt,
                            subtitle = "Chapter ${quiz.chapterId} · ${quiz.type.label}",
                            snippet = "Ans: ${quiz.correctAnswer}"
                        )
                    )
                }
            }
        }

        return results.take(40)
    }
}
