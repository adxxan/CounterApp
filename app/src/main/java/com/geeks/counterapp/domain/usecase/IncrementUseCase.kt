package com.geeks.counterapp.domain.usecase

import com.geeks.counterapp.domain.repository.CounterRepository

class IncrementUseCase (
    val repository: CounterRepository
){
    fun increment() = repository.increment()
}