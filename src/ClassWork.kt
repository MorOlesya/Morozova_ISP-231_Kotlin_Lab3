fun main() {
    //Шаг 1
    var number = 1
    while (number <= 5) {
        println("Число: $number")
        number++
    }

    //Шаг 2
    var number2 = 1
    while (number2 <= 10) {
        println("Число: $number2")
        number2++
        if (number2 == 5) {
            println("Оснавливаемся на $number2")
            break
        }
    }

    var number3 = 0
    while (number3 <= 10) {
        println("Число: $number3")
        number3++
        if (number3 == 3) {
            println("Оснавливаемся на $number3")
            continue
        }
        println(number3)
    }

    println("Напишете что-нибудь (для выхода введите 'выход'): ")
    while (true) {
        val input = readLine()
        if (input == "выход") {
            println("До свидания!")
            break
        }
        println("Вы ввели: $input")
    }

    var letter = 'A'
    while (letter <= 'Z') {
        print(letter)
        letter++
    }



    var number4: Int
    do {
        print("Введите число больше 10: ")
        number4 = readln().toInt()
    } while (number4 <= 10)
    println("Спасибо! Вы ввели $number4")

    print("Введите пароль: ")
    var password: String? = readln()

    while (password != "qwerty") {
        print("Ввыдите пароль: ")
        password = readln()
    }
    println("Доступ разрешён!")



    for (i in 1..5) {
        println("Шаг $i")
    }

    val fruits = listOf("apple", "banana", "cherry")
    for (fruit in fruits) {
        println("Фрукт: $fruit")
    }

    val sentence = "Kotlin is awesome"
    val words = sentence.split(" ")
    println(words)

    val data = "apple,banana,orange"
    val fruits2 = data.split(",")
    for (fruit in fruits2) {
        println(fruit)
    }

    val messy = "word1,word2;word3|word4"
    val parts = messy.split(",", ";", "|")
    println(parts)

    val fullName = "Иванов Иван"
    val parts2  = fullName.split(" ")
    val lastName = parts2[0]
    val firstName = parts2[1]
    println("Фамилия: $lastName, Имя: $firstName")

    print("Введите числа через пробел: ")
    val input = readln()
    val numbera = input.split(" ")
    var sum = 0
    for (number in numbera) {
        sum += number.toInt()
    }
    println("Сумма чисел: $sum")



}