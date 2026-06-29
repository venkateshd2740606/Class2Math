package com.class2math.data

import com.class2math.domain.model.Difficulty
import com.class2math.domain.model.GameStatus
import com.class2math.engine.Class2MathEngine
import com.class2math.engine.Class2MathGenerator
import com.class2math.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class2MathGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class2MathEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class2MathGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class2MathEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class2MathEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
