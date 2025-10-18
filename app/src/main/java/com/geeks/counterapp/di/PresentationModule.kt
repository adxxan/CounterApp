package com.geeks.counterapp.di

import com.geeks.counterapp.presentation.ui.CounterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {

    viewModel { CounterViewModel(get(), get(), get(), get()) }
}
