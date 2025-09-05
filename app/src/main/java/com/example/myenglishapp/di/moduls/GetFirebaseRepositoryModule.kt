package com.example.myenglishapp.di.moduls

import com.example.myenglishapp.domain.FirebaseRepository
import com.example.myenglishapp.domain.FirebaseTask
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class GetFirebaseRepositoryModule {
    @Binds
    abstract fun bindFirebaseRepositoryTask(
        firebaseRepository: FirebaseRepository
    ): FirebaseTask
}