package com.class2math.engine

import com.class2math.domain.model.Difficulty

object TutorialLevels {

    val all = (0 until 5).map { index ->
        Class2MathGenerator.buildLevel(
            seed = index + 1L,
            levelNumber = index + 1,
            difficulty = Difficulty.BEGINNER,
            lessonIndex = index,
            isTutorial = true
        )
    }

    fun getTutorialLevel(index: Int) = all.getOrNull(index)
}
