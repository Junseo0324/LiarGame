package com.devhjs.liargame.domain.model

data class Player(
    val id: Int,
    val role: Role,
    val isRoleChecked: Boolean = false
)
