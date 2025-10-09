package com.geeks.counterapp.data.api

import com.geeks.counterapp.data.model.CounterDto

class CounterApi {

    private var count = 0
    private var typeOfOperation = ""

    fun increment(){
        count++
        typeOfOperation = "increment"
    }

    fun decrement(){
        count--
        typeOfOperation = "decrement"
    }

    fun reset() {
        count = 0
        typeOfOperation = "reset"
    }

    fun getCount(): CounterDto{
        return CounterDto(
            count = count,
            typeOfOperation = typeOfOperation,
            time = System.currentTimeMillis()
        )
    }
}