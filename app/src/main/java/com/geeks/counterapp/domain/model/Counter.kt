package com.geeks.counterapp.domain.model

data class Counter (
    val count: Int,
    val typeOfOperation: TypeOfOperation,
    val time: Long

)