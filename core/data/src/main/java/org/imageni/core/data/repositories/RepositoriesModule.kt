package org.imageni.core.data.repositories

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.imageni.core.data.repositories.login.LoginRepository
import org.imageni.core.data.repositories.login.LoginRepositoryImp
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoriesModule {

    @Binds
    @Singleton
    abstract fun bindLoginRepository(
        impl: LoginRepositoryImp
    ): LoginRepository

}