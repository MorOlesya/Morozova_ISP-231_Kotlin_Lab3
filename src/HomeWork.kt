import kotlin.random.Random

fun main() {
    //Задание 1
    println("Задание 1")
    val target = Random.nextInt(1, 100)
    println("Угадай число от 1 до 100")
    while (true) {
        print("Введите число: ")
        val input = readln().toInt()

        when {
            input < target -> println("Загаданное число больше.")
            input > target -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $target")
                break
            }
        }
    }

    //Задание 2
    println()
    println("Задание 2")

    fun countVowels(str: String) {
        val vowelLetters = listOf('e', 'y', 'u', 'i', 'o', 'a')
        var sum = 0
        for (letter in str.lowercase()) {
            if (letter in vowelLetters) {
                sum++
            }
        }
        println("Гласных букв в строке: $sum")
    }

    println("Введите строку")
    val input = readln()
    countVowels(input)

    //Задание 3
    println()
    println("Задание 3")
    print("Введите число N: ")
    var N = readln().toInt()
    while (N > 0) {
        println(N)
        N--
    }

    //Задание 4
    println()
    println("Задание 4")
    fun GetPassword() {
        val lenght = Random.nextInt(8, 17)
        var password = ""
        for (i in 1..lenght) {
            var choice = Random.nextInt(1,5)
            when {
                choice == 1 -> {
                    val lowerLetters = listOf('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'z', 'x', 'c', 'v', 'b', 'n', 'm')
                    choice = Random.nextInt(0, 26)
                    password += lowerLetters[choice]
                }

                choice == 2 -> {
                    val lowerLetters = listOf('Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O', 'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'Z', 'X', 'C', 'V', 'B', 'N', 'M')
                    choice = Random.nextInt(0, 26)
                    password += lowerLetters[choice]
                }

                choice == 3 -> {
                    val digits = listOf('0', '1', '2', '3', '4', '5', '6', '7', '8', '9')
                    choice = Random.nextInt(0, 10)
                    password += digits[choice]
                }

                choice == 4 -> {
                    val symbols = listOf(
                        '!',
                        '@',
                        '#',
                        '$',
                        '%',
                        '^',
                        '&',
                        '*',
                        '(',
                        ')',
                        '-',
                        '_',
                        '=',
                        '+',
                        '[',
                        ']',
                        '{',
                        '}',
                        ';',
                        ':',
                        "'",
                        '"',
                        ',',
                        '.',
                        '<',
                        '>',
                        '/',
                        '?',
                        '\\',
                        '|',
                        '~'
                    )
                    choice = Random.nextInt(0,31)
                    password += symbols[choice]
                }
            }
        }
        println("Ваш пароль: $password")
    }
    GetPassword()

    //Задание 5
    println()
    println("Задание 5")
    print("Введите ваше имя: ")
    val name = readln()
    println("Ответьте на три вопроса")
    println("Сколько месяцев в году?")
    val answer1 = readln()
    println("В скольких месяцах 28 дней?")
    val answer2 = readln()
    println("Что идёт после весны?")
    val answer3= readln()
    val feedback = listOf("Ты молодец!", "Ты крутой!", "Хорошая работа!", "Замечательно!")
    println("Ответ на вопрос 1: 12, вы ответели: $answer1")
    println("Ответ на вопрос 2: 12, вы ответели: $answer2")
    println("Ответ на вопрос 3: лето, вы ответели: $answer3")
    val randomFeedback = Random.nextInt(0,4)
    println("${feedback[randomFeedback]}")

    //Задание 6
    println()
    println("Задание 6")
    print("Введите число N: ")
    val N_6 = readln().toInt()
    var sum = 0
    for (i in 1..N_6) {
        sum += i
    }
    println("Сумма равна $sum")

    //Задание 7
    println()
    println("Задание 7")
    for (i in 1..10) {
        println("Кубик брошен, выпало ${Random.nextInt(1,7)}")
    }

    //Задание 8
    println()
    println("Задание 8")
    val rng1 = Random.nextInt(0,6)
    val rng2 = Random.nextInt(0,6)
    val rng3 = Random.nextInt(0,6)
    if (rng1 == rng2 && rng2 == rng3) {
        println("Джекпот!")
    } else {
        println("Не повезло...")
    }

    //Задание 9
    println()
    println("Задание 9")
    var bankAccount = Random.nextInt(100, 1000)
    println("У вас $bankAccount рублей")
    while (bankAccount > 0) {
        val spendingMoney = Random.nextInt(10, 100)
        println("У вас осталось ${bankAccount - spendingMoney} рублей, вычли $spendingMoney рублей")
        bankAccount -= spendingMoney
    }
    println("У вас кончились деньги! Ваш баланс: $bankAccount рублей")

    //Задание 10
    println()
    println("Задание 10")
    val daysOfWeek = listOf("Понедельник", "Вторник", "Среду", "Четверг", "Пятницу", "Субботу", "Воскресенье")
    for (i in 0..daysOfWeek.size - 1) {
        val temperature = Random.nextInt(-10, 31)
        if (temperature < 0) println("В ${daysOfWeek[i]} температура: $temperature")
    }
}