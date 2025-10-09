package com.geeks.counterapp.domain.usecase

import com.geeks.counterapp.domain.repository.CounterRepository

class ResetUseCase (
    val repository: CounterRepository
){
    fun reset() = repository.reset()
}