package com.devhjs.liargame.domain.usecase

import com.devhjs.liargame.domain.model.KeywordPair
import com.devhjs.liargame.domain.repository.KeywordRepository
import javax.inject.Inject

class GetGameKeywordsUseCase @Inject constructor(
    private val keywordRepository: KeywordRepository
) {
    suspend operator fun invoke(category: String): KeywordPair {
        return keywordRepository.getKeyword(category)
    }
    
    suspend fun getCategories(): List<String> {
        return keywordRepository.getCategories()
    }
}
