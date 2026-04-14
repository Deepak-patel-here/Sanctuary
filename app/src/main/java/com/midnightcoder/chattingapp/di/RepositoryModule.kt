package com.midnightcoder.chattingapp.di

import com.midnightcoder.chattingapp.data.remote.repoimpl.AuthRepoImpl
import com.midnightcoder.chattingapp.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAuthRepository(
        impl: AuthRepoImpl
    ): AuthRepository
}