package com.geeks.counterapp.presentation.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.geeks.counterapp.domain.usecase.DecrementUseCase
import com.geeks.counterapp.domain.usecase.GetCountUseCase
import com.geeks.counterapp.domain.usecase.IncrementUseCase
import com.geeks.counterapp.domain.usecase.ResetUseCase

class CounterViewModel(
    private val incrementUseCase: IncrementUseCase,
    private val decrementUseCase: DecrementUseCase,
    private val resetUseCase: ResetUseCase,
    private val getCountUseCase: GetCountUseCase
) : ViewModel() {

    private val _count = MutableLiveData<Int>()
    val count: LiveData<Int> get() = _count

    init {
        loadCount()
    }

    private fun loadCount() {
        _count.value = getCountUseCase.getCount().count
    }

    fun increment() {
        incrementUseCase.increment()
        loadCount()
    }

    fun decrement() {
        decrementUseCase.decrement()
        loadCount()
    }

    fun reset() {
        resetUseCase.reset()
        loadCount()
    }
}
