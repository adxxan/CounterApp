package com.geeks.counterapp.domain.usecase

import com.geeks.counterapp.domain.repository.CounterRepository

class GetCountUseCase (
    val repository: CounterRepository
){
    fun getCount() = repository.getCount()
}