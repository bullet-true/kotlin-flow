package org.example

class GameCard {
    private val numbers = (1..90).shuffled()
    val numbersList = getNumbers()

    /** Функция заполнения карточки. Пустые ячейки заполняются нулями для наглядности **/
    private fun getNumbers(): MutableList<MutableList<Int>> {
        val list = MutableList(3) { MutableList(9) { 0 } }
        var index = 0
        for (i in 0 until 3) {
            for (j in 0 until 5) {
                list[i][j] = numbers[index++]
            }
        }
        return list.map { it.shuffled().toMutableList() }.toMutableList()
    }

    fun printNumbersList() {
        for (row in numbersList) {
            println(row)
        }
    }
}