package org.example

fun main() {
    var lastWord: String? = null
    val lock = Any()

    val chickenThread = Thread {
        repeat(5) {
            synchronized(lock) {
                println("Курица")
                lastWord = "Курица"
            }
            Thread.sleep(100)
        }
    }

    val eggThread = Thread {
        repeat(5) {
            synchronized(lock) {
                println("Яйцо")
                lastWord = "Яйцо"
            }
            Thread.sleep(100)
        }
    }

    chickenThread.start()
    eggThread.start()

    // Ожидаем завершения потоков с проверкой isAlive()
    while (chickenThread.isAlive || eggThread.isAlive) {
        if (chickenThread.isAlive) {
            chickenThread.join(100)
        }
        if (eggThread.isAlive) {
            eggThread.join(100)
        }
    }

    // Определяем победителя
    println("\nРезультат спора:")
    when (lastWord) {
        "Курица" -> println("Курица появилась первой!")
        "Яйцо" -> println("Яйцо появилось первым!")
        else -> println("Ничья! Спор не разрешен.")
    }
}