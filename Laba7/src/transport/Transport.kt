package transport
open class Transport(
    val name: String,
    val speed: Int,
    val capacity: Int
) {
    open fun describe() {
        println("Транспорт: $name, Скорость: $speed, Вместимость: $capacity персонажей")
    }

    open fun move() {
        println("$name перемещается")
    }

    open fun specialAbility() {
        println("$name использует специальную способность")
    }
}

class Horse(name: String = "Боевой конь", speed: Int = 60, capacity: Int = 2)
    : Transport(name, speed, capacity) {

    override fun move() {
        println("$name скачет по равнинам")
    }

    override fun specialAbility() {
        println("$name может ускориться в бою")
    }

    override fun describe() {
        println("Лошадь: $name, Скорость: $speed, Вместимость: $capacity всадника")
    }
}

class Dragon(name: String = "Дракон", speed: Int = 120, capacity: Int = 1)
    : Transport(name, speed, capacity) {

    override fun move() {
        println("$name летит высоко над землёй")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }

    override fun describe() {
        println("Дракон: $name, Скорость: $speed, Вместимость: $capacity героя")
    }
}

class Boat(name: String = "Рыбацкая лодка", speed: Int = 30, capacity: Int = 4)
    : Transport(name, speed, capacity) {

    override fun move() {
        println("$name плывёт по воде")
    }

    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}

class Teleport(name: String = "Магический портал", speed: Int = 1000, capacity: Int = 10)
    : Transport(name, speed, capacity) {

    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }

    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }

    override fun describe() {
        println("Телепорт: $name, Скорость: мгновенная, Вместимость: $capacity персонажей")
    }
}