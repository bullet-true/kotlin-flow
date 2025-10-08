package org.example

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object Generator {
    private val scope = CoroutineScope(Job() + Dispatchers.Default)
    private val _sharedFlow = MutableSharedFlow<Int>()
    val sharedFlow = _sharedFlow.asSharedFlow()
    private val numbersList = (1..90).shuffled()

    init {
        scope.launch {
            delay(50)
            for (number in numbersList) {
                println("Итерация номер ${numbersList.indexOf(number) + 1}")
                println("Ведущий достаёт из мешка боченок с номером $number")
                _sharedFlow.emit(number)
                delay(100)
            }
        }
    }
}