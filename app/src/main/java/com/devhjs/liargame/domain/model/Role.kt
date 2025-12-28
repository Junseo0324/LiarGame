package com.devhjs.liargame.domain.model

sealed interface Role {
    data class Citizen(val keyword: String) : Role
    data class Liar(val keyword: String) : Role
}
