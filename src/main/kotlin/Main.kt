package org.example

import kotlinx.coroutines.*

fun main() {
    val playerOne = Player("Mike")
    val playerTwo = Player("Bob")

    val job1 = Job()
    val job2 = Job()

    runBlocking {
        launch(job1) {
            Generator.sharedFlow.collect { number ->
                playerOne.checkNumber(number)
                if (playerOne.checkRow()) {  // если первый игрок выиграл, то отменяем его Job и Job второго игрока
                    cancel()
                    job2.cancel()
                }
                delay(50)
            }
        }

        launch(job2) {
            Generator.sharedFlow.collect { number ->
                playerTwo.checkNumber(number)
                if (playerTwo.checkRow()) {  // если второй игрок выиграл, то отменяем его Job и Job первого игрока
                    cancel()
                    job1.cancel()
                }
                delay(50)
            }
        }
        job1.complete()
        job2.complete()
        job1.join()
        job2.join()
    }
}