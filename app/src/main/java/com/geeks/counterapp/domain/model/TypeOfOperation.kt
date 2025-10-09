package com.geeks.counterapp.domain.model

enum class TypeOfOperation(val value: String) {
    INCREMENT("increment"),
    DECREMENT("decrement"),
    RECET("reset"),
    EMPTY("");

    companion object{
        fun valueOf(operation: String?) = operation?.let {
                TypeOfOperation.entries.first{ operation == it.value}
            } ?: EMPTY
    }

}