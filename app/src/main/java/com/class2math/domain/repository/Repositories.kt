package com.class2math.domain.repository

import com.class2math.domain.model.Achievement
import com.class2math.domain.model.ChallengeRecord
import com.class2math.domain.model.ChallengeType
import com.class2math.domain.model.Class2MathGame
import com.class2math.domain.model.Class2MathLevel
import com.class2math.domain.model.Difficulty
import com.class2math.domain.model.EconomyState
import com.class2math.domain.model.PuzzleProfile
import com.class2math.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class2MathGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class2MathGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class2MathGame?
    suspend fun createEndlessGame(wave: Int): Class2MathGame
    suspend fun saveGame(game: Class2MathGame): Long
    suspend fun getGame(gameId: Long): Class2MathGame?
    suspend fun getInProgressGame(): Class2MathGame?
    fun observeInProgressGame(): Flow<Class2MathGame?>
    suspend fun completeGame(game: Class2MathGame): Class2MathGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class2MathLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class2MathGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class2MathGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class2MathGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class2math.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class2math.domain.model.UserPreferences) -> com.class2math.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
