package com.devhjs.liargame.di

import com.devhjs.liargame.data.repository.GameRepositoryImpl
import com.devhjs.liargame.data.repository.KeywordRepositoryImpl
import com.devhjs.liargame.domain.repository.GameRepository
import com.devhjs.liargame.domain.repository.KeywordRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindKeywordRepository(
        keywordRepositoryImpl: KeywordRepositoryImpl
    ): KeywordRepository

    @Binds
    @Singleton
    abstract fun bindGameRepository(
        gameRepositoryImpl: GameRepositoryImpl
    ): GameRepository
}
