package com.devhjs.liargame.data.repository

import com.devhjs.liargame.domain.model.GameState
import com.devhjs.liargame.domain.model.Player
import com.devhjs.liargame.domain.repository.GameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameRepositoryImpl @Inject constructor() : GameRepository {

    private val _gameState = MutableStateFlow<GameState>(GameState.Setup)
    override val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _players = MutableStateFlow<List<Player>>(emptyList())
    override val players: StateFlow<List<Player>> = _players.asStateFlow()

    private val _currentKeyword = MutableStateFlow("")
    override val currentKeyword: StateFlow<String> = _currentKeyword.asStateFlow()

    override suspend fun initGame(players: List<Player>, keyword: String) {
        _players.value = players
        _currentKeyword.value = keyword
        _gameState.value = GameState.RoleCheck
    }

    override suspend fun confirmRole(playerId: Int) {
        _players.update { currentPlayers ->
            currentPlayers.map { player ->
                if (player.id == playerId) {
                    player.copy(isRoleChecked = true)
                } else {
                    player
                }
            }
        }
    }

    override suspend fun setPlayingPhase(endTime: Long) {
        _gameState.value = GameState.Playing(endTime)
    }

    override suspend fun finishGame(liarIds: List<Int>, keyword: String) {
        _gameState.value = GameState.Result(liarIds, keyword)
    }

    override suspend fun resetGame() {
        _players.value = emptyList()
        _currentKeyword.value = ""
        _gameState.value = GameState.Setup
    }
}
