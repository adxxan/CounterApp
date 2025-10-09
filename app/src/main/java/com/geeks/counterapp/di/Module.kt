package com.geeks.counterapp.di

import com.geeks.counterapp.presentation.ui.CounterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { com.geeks.counterapp.data.api.CounterApi() }

    factory<com.geeks.counterapp.domain.repository.CounterRepository> {
        com.geeks.counterapp.data.repository.CounterRepositoryImpl(get())
    }

    factory { com.geeks.counterapp.domain.usecase.DecrementUseCase(get()) }
    factory { com.geeks.counterapp.domain.usecase.IncrementUseCase(get()) }
    factory { com.geeks.counterapp.domain.usecase.ResetUseCase(get()) }
    factory { com.geeks.counterapp.domain.usecase.GetCountUseCase(get()) }

    viewModel { CounterViewModel(get(), get(), get(), get()) }
}
