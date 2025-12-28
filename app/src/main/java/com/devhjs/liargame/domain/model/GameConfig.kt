package com.devhjs.liargame.domain.model

data class GameConfig(
    val totalPlayers: Int = 3,
    val liarCount: Int = 1,
    val category: String = "랜덤"
)
