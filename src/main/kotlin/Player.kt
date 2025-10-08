package org.example

class Player(private val name: String) {
    private val gameCard = GameCard()

    /** Функция для проверки числа с потока и его зачеркивания в карточке, если оно совпадает.
     * Зачеркнутый номер меняется на цифру "-1" для наглядности при выводе в консоль  **/
    fun checkNumber(num: Int) {
        for (i in 0 until 3) {
            for (j in 0 until 9) {
                if (gameCard.numbersList[i][j] == num) {
                    gameCard.numbersList[i][j] = -1
                    println("Игрок $name зачеркнул цифру $num в строке ${i + 1} и столбце ${j + 1}")
                }
            }
        }
        println("------------ Player $name ------------")
        gameCard.printNumbersList()
        println("--------------------------------------")
    }

    /** Функция для проверки строки, при пяти зачеркнутых цифрах в какой-либо строке, игрок выигрывает **/
    fun checkRow(): Boolean {
        var isWin = false
        for (row in gameCard.numbersList) {
            if (row.count { it == -1 } == 5) {
                isWin = true
                println("Игрок $name выиграл")
            }
        }
        return isWin
    }
}