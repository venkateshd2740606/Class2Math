package com.class2math.engine

import com.class2math.domain.model.Class2MathLevel
import com.class2math.domain.model.Difficulty
import com.class2math.domain.model.GenerationProfile

object Class2MathGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): Class2MathLevel {
        val lessonIndex = resolveLessonIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, lessonIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class2MathLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Class 2 Math Level\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        lessonIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false,
        timedChallenge: Boolean = false
    ): Class2MathLevel {
        val template = MathLessonBank.byIndex(lessonIndex)
        return Class2MathLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            topic = template.topic,
            questions = template.questions,
            timedChallenge = timedChallenge,
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    private fun resolveLessonIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % MathLessonBank.all.size
        return (base + profile.lessonOffsetModifier).coerceIn(0, MathLessonBank.all.lastIndex)
    }
}
