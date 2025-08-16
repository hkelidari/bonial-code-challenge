package com.hosseink.bonial.core.di

import com.hosseink.bonial.core.data.DefaultNetworkMonitor
import com.hosseink.bonial.core.data.NetworkMonitor
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class ConnectivityModule {

    @Binds
    abstract fun bindNetworkMonitor(networkMonitorImpl: DefaultNetworkMonitor): NetworkMonitor
}