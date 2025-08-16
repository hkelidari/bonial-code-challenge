package com.hosseink.bonial.feature.brochure.di

import com.hosseink.bonial.feature.brochure.data.DefaultBrochureRepository
import com.hosseink.bonial.feature.brochure.data.network.datasource.BrochureNetworkDataSource
import com.hosseink.bonial.feature.brochure.data.network.datasource.RetrofitBrochureNetworkDataSource
import com.hosseink.bonial.feature.brochure.domain.BrochureRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BrochureRepositoryModule {

    @Binds
    abstract fun bindBrochureNetworkDataSource(
        brochureNetworkDataSourceImpl: RetrofitBrochureNetworkDataSource
    ): BrochureNetworkDataSource

    @Binds
    abstract fun bindBrochureRepository(
        brochureRepositoryImpl: DefaultBrochureRepository
    ): BrochureRepository
}