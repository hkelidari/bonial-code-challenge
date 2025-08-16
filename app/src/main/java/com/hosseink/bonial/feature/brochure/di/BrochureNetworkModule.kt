package com.hosseink.bonial.feature.brochure.di

import com.hosseink.bonial.feature.brochure.data.network.BrochureApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object BrochureNetworkModule {

    @Provides
    fun provideBrochureApi(retrofit: Retrofit): BrochureApi =
        retrofit.create(BrochureApi::class.java)
}