fun getGameChoice(optionsParam: Array<String>): String {
    return optionsParam[(Math.random() * optionsParam.size).toInt()]
}

fun getUserChoice(optionsParam: Array<String>): String {
    var userInput: String

    while (true) {
        print("Ваш выбор (Камень, Бумага, Ножницы): ")
        userInput = readln()

        if (userInput != "" && userInput in optionsParam) {
            return userInput
        }
        println("Неверный выбор. Попробуйте снова.")
    }
}

fun printResult(userChoice: String, gameChoice: String) {
    val result: String

    if (userChoice == gameChoice) {
        result = "Ничья!"
    } else if ((userChoice == "Камень" && gameChoice == "Ножницы") ||
        (userChoice == "Бумага" && gameChoice == "Камень") ||
        (userChoice == "Ножницы" && gameChoice == "Бумага")) {
        result = "Вы победили!"
    } else {
        result = "Вы проиграли!"
    }

    println("Ваш выбор: $userChoice. Я выбираю: $gameChoice. $result")
}

fun main() {
    val options = arrayOf("Камень", "Бумага", "Ножницы")
    val gameChoice = getGameChoice(options)
    val userChoice = getUserChoice(options)
    printResult(userChoice, gameChoice)
}