package com.class2math.multiplayer

import com.class2math.domain.model.Class2MathGame
import com.class2math.domain.model.Difficulty
import com.class2math.domain.model.MathStepMode
import com.class2math.domain.model.MultiplayerMode
import com.class2math.domain.model.MultiplayerSession
import com.class2math.engine.Class2MathEngine
import com.class2math.engine.Class2MathGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class2MathGame? = null
    private var botGame: Class2MathGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class2MathGenerator.generate(seed, 1, difficulty)
        val game = Class2MathEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class2MathGame? = playerGame

    fun applyPlayerAction(game: Class2MathGame, action: (Class2MathGame) -> Class2MathGame): Class2MathGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class2MathGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            MathStepMode.VISUAL -> {
                if (Class2MathEngine.canNextVisual(game)) {
                    Class2MathEngine.nextVisualQuestion(game)
                } else {
                    Class2MathEngine.nextStep(game)
                }
            }
            MathStepMode.PRACTICE, MathStepMode.CHALLENGE -> {
                val answer = Class2MathEngine.botAnswer(game) ?: return game
                val answered = Class2MathEngine.submitAnswer(game, answer)
                Class2MathEngine.advanceAfterAnswer(answered)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(localScore = session.localScore + 1, activePlayerName = playerName)
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(remoteScore = session.remoteScore + 1, activePlayerName = playerName)
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class2MathGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class2MathEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
