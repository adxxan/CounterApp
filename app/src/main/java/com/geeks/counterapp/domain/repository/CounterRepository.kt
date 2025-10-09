package com.geeks.counterapp.domain.repository

import com.geeks.counterapp.domain.model.Counter

interface CounterRepository {

    fun increment()

    fun decrement()

    fun reset()

    fun getCount(): Counter

}