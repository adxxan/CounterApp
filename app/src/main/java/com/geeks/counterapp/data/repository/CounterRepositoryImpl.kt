package com.geeks.counterapp.data.repository

import com.geeks.counterapp.data.api.CounterApi
import com.geeks.counterapp.domain.model.Counter
import com.geeks.counterapp.domain.model.TypeOfOperation
import com.geeks.counterapp.domain.repository.CounterRepository

class CounterRepositoryImpl(
    private val api: CounterApi,
) : CounterRepository {



    override fun increment() {
        api.increment()
    }

    override fun decrement() {
        api.decrement()
    }

    override fun reset() {
        api.reset()
    }

    override fun getCount(): Counter {
        val data = api.getCount()
        return Counter(
            count = data.count ?: 0,
            typeOfOperation = TypeOfOperation.valueOf(data.typeOfOperation),
            time = data.time ?: 0L
        )
    }

}