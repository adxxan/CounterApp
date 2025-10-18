package com.geeks.counterapp.di

import com.geeks.counterapp.domain.usecase.DecrementUseCase
import com.geeks.counterapp.domain.usecase.GetCountUseCase
import com.geeks.counterapp.domain.usecase.IncrementUseCase
import com.geeks.counterapp.domain.usecase.ResetUseCase
import org.koin.dsl.module

val domainModule = module {

    factory { DecrementUseCase(get()) }
    factory { IncrementUseCase(get()) }
    factory { ResetUseCase(get()) }
    factory { GetCountUseCase(get()) }
}

