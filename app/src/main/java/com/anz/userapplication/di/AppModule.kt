package com.anz.userapplication.di


import com.anz.userapplication.data.NetworkHelper
import com.anz.userapplication.data.UserApiService
import com.anz.userapplication.data.UserRepositoryImpl
import com.anz.userapplication.domain.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {

        return Retrofit.Builder()
            .baseUrl(
                "https://fake-json-api.mock.beeceptor.com/"
            )
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideUserApi(
        retrofit: Retrofit
    ): UserApiService {

        return retrofit.create(UserApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideRepository(
        api: UserApiService,
        networkHelper: NetworkHelper
    ): UserRepository {

        return UserRepositoryImpl(api,networkHelper)
    }
}