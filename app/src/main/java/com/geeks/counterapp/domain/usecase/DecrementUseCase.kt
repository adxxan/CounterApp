package com.geeks.counterapp.domain.usecase

import com.geeks.counterapp.domain.repository.CounterRepository

class DecrementUseCase (
    val repository: CounterRepository
){
    fun decrement() = repository.decrement()
}