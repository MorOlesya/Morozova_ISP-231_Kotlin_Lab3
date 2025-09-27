fun main() {
    var level = 0

    println("Добро пожаловать в подземелье!")

    while (level < 5) {
        println("\nВы на уровне $level")
        println("Выберети действие: [1] Вперёд | [2] Осмотреться | [0] Сдаться")

        val input = readLine()
        when (input) {
            "1" -> {
                level++
                println("Вы переходите на уровень $level")
            }
            "2" -> {
                println("Вы осматриваетесь. Тут ничего интересного.")
                continue
            }
            "0" -> {
                println("Вы сдались. Игра окончена.")
                break
            }
            else -> {
                println("Неверный ввод. Попробуйте снова.")
                continue
            }
        }

        if (level == 5) {
            println("Похздравляю! Вы выбрались из подземелья!!")
        }
    }
}