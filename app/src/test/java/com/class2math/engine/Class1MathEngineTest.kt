package com.class2math.engine

import com.class2math.domain.model.Difficulty
import com.class2math.domain.model.Class2MathLevel
import com.class2math.domain.model.MathStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Class2MathEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class2MathEngine.validateLevel(level))
    }

    @Test
    fun nextVisualQuestion_advancesThroughVisuals() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2MathEngine.createInitialGame(level)
        assertEquals(0, game.visualQuestionIndex)
        game = Class2MathEngine.nextVisualQuestion(game)
        assertEquals(1, game.visualQuestionIndex)
    }

    @Test
    fun nextStep_advancesFromVisualToPractice() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2MathEngine.createInitialGame(level)
        repeat(level.questions.size - 1) { game = Class2MathEngine.nextVisualQuestion(game) }
        game = Class2MathEngine.nextStep(game)
        assertEquals(MathStepMode.PRACTICE, game.currentStep)
    }

    @Test
    fun submitAnswer_correctAdvancesQuestion() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2MathEngine.createInitialGame(level)
        repeat(level.questions.size - 1) { game = Class2MathEngine.nextVisualQuestion(game) }
        game = Class2MathEngine.nextStep(game)
        val q = level.questions[0]
        game = Class2MathEngine.submitAnswer(game, q.correctIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = Class2MathEngine.advanceAfterAnswer(game)
        assertEquals(1, game.currentQuestionIndex)
    }

    @Test
    fun mathLessonBank_hasAtLeast20Lessons() {
        assertTrue(MathLessonBank.all.size >= 20)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = Class2MathGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class2MathEngine.validateLevel(level))
    }

    @Test
    fun campaign_has24Levels() {
        assertEquals(24, Class2MathLevel.CAMPAIGN_LEVELS)
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2MathEngine.createInitialGame(level)
        repeat(level.questions.size - 1) { game = Class2MathEngine.nextVisualQuestion(game) }
        game = Class2MathEngine.nextStep(game)
        assertTrue(Class2MathEngine.canApplyHint(game))
        val hinted = Class2MathEngine.applyHint(game)
        assertTrue(hinted.eliminatedPracticeOptions[0].isNotEmpty())
        assertFalse(hinted.eliminatedPracticeOptions[0].contains(level.questions[0].correctIndex))
    }
}
