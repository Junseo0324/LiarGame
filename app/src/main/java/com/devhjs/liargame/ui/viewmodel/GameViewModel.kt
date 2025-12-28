package com.devhjs.liargame.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devhjs.liargame.domain.model.GameConfig
import com.devhjs.liargame.domain.model.GameState
import com.devhjs.liargame.domain.model.Player
import com.devhjs.liargame.domain.repository.GameRepository
import com.devhjs.liargame.domain.usecase.GetGameKeywordsUseCase
import com.devhjs.liargame.domain.usecase.StartGameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val gameRepository: GameRepository,
    private val startGameUseCase: StartGameUseCase,
    private val getGameKeywordsUseCase: GetGameKeywordsUseCase
) : ViewModel() {

    val gameState: StateFlow<GameState> = gameRepository.gameState
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), GameState.Setup)

    val players: StateFlow<List<Player>> = gameRepository.players
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        
    val currentKeyword: StateFlow<String> = gameRepository.currentKeyword
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    suspend fun getCategories(): List<String> = getGameKeywordsUseCase.getCategories()

    fun startGame(config: GameConfig) {
        viewModelScope.launch {
            startGameUseCase(config)
        }
    }

    fun confirmRole(playerId: Int) {
        viewModelScope.launch {
            gameRepository.confirmRole(playerId)
        }
    }
    
    fun setPlayingPhase() {
        viewModelScope.launch {
            // Default 5 minutes for now, or passed from config
            gameRepository.setPlayingPhase(System.currentTimeMillis() + 5 * 60 * 1000)
        }
    }

    fun resetGame() {
        viewModelScope.launch {
            gameRepository.resetGame()
        }
    }
    
    fun finishGame(guessedLiarIds: List<Int>) {
        viewModelScope.launch {
            // MVP: Reveal actual liars regardless of guess
            val actualLiars = players.value.filter { it.role is com.devhjs.liargame.domain.model.Role.Liar }.map { it.id }
            gameRepository.finishGame(actualLiars, currentKeyword.value)
        }
    }
}
