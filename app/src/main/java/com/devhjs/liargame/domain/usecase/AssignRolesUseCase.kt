package com.devhjs.liargame.domain.usecase

import com.devhjs.liargame.domain.model.Player
import com.devhjs.liargame.domain.model.Role
import javax.inject.Inject
import kotlin.random.Random

import com.devhjs.liargame.domain.model.KeywordPair

class AssignRolesUseCase @Inject constructor() {

    operator fun invoke(totalPlayers: Int, liarCount: Int, keywordPair: KeywordPair): List<Player> {
        val roles = mutableListOf<Role>()
        repeat(liarCount) { roles.add(Role.Liar(keywordPair.liar)) }
        repeat(totalPlayers - liarCount) { roles.add(Role.Citizen(keywordPair.normal)) }
        roles.shuffle()

        return roles.mapIndexed { index, role ->
            Player(id = index, role = role)
        }
    }
}
