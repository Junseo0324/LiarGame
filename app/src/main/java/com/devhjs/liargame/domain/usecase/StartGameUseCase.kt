package com.devhjs.liargame.domain.usecase

import com.devhjs.liargame.domain.model.GameConfig
import com.devhjs.liargame.domain.repository.GameRepository
import javax.inject.Inject

class StartGameUseCase @Inject constructor(
    private val gameRepository: GameRepository,
    private val getGameKeywordsUseCase: GetGameKeywordsUseCase,
    private val assignRolesUseCase: AssignRolesUseCase
) {
    suspend operator fun invoke(config: GameConfig) {
        val keywordPair = getGameKeywordsUseCase(config.category)
        val players = assignRolesUseCase(config.totalPlayers, config.liarCount, keywordPair)
        gameRepository.initGame(players, keywordPair.normal)
    }
}
