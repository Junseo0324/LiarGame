package com.devhjs.liargame.domain.repository

import com.devhjs.liargame.domain.model.KeywordPair

interface KeywordRepository {
    suspend fun getCategories(): List<String>
    suspend fun getKeyword(category: String): KeywordPair
}
