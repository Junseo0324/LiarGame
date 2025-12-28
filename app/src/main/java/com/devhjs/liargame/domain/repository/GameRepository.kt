package com.devhjs.liargame.domain.repository

import com.devhjs.liargame.domain.model.GameState
import com.devhjs.liargame.domain.model.Player
import kotlinx.coroutines.flow.StateFlow

interface GameRepository {
    val gameState: StateFlow<GameState>
    val players: StateFlow<List<Player>>
    val currentKeyword: StateFlow<String>

    suspend fun initGame(players: List<Player>, keyword: String)
    suspend fun confirmRole(playerId: Int)
    suspend fun setPlayingPhase(endTime: Long)
    suspend fun finishGame(liarIds: List<Int>, keyword: String)
    suspend fun resetGame()
}
