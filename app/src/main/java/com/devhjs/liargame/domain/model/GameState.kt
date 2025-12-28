package com.devhjs.liargame.domain.model

sealed interface GameState {
    data object Setup : GameState
    data object RoleCheck : GameState
    data class Playing(val endTime: Long) : GameState
    data class Result(val liarIds: List<Int>, val keyword: String) : GameState
}
