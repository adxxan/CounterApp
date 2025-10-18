package com.geeks.counterapp.di

import com.geeks.counterapp.data.api.CounterApi
import com.geeks.counterapp.data.repository.CounterRepositoryImpl
import com.geeks.counterapp.domain.repository.CounterRepository
import org.koin.dsl.module

val dataModule = module {

    single { CounterApi() }

    factory<CounterRepository> { CounterRepositoryImpl(get()) }
}
