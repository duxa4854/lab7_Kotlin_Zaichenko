package pets

open class Pet(
    val name: String,
    val speed: Int,
    val maxHealth: Int
) {
    open fun describe() {
        println("Питомец: $name, Здоровье: $maxHealth, Скорость: $speed")
    }

    open fun makeSound() {
        println("$name подаёт голос.")
    }
}

class Wolf(name: String) : Pet(name = name, speed = 100, maxHealth = 250) {
    val packSize: Int = 5

    override fun makeSound() {
        println("$name воет.")
    }

    override fun describe() {
        super.describe()
        println("У $name размер стаи - $packSize")
    }
}

class Cat(name: String) : Pet(name = name, speed = 80, maxHealth = 150) {
    val stealthLevel: Int = 90

    override fun makeSound() {
        println("$name мяукает.")
    }

    override fun describe() {
        super.describe()
        println("Наш $name очень скрытный ($stealthLevel скрытность!) и тихий!")
    }
}

class Eagle(name: String) : Pet(name = name, speed = 250, maxHealth = 50) {
    val flightHeight: Int = 1000

    override fun makeSound() {
        println("$name кричит.")
    }

    override fun describe() {
        super.describe()
        println("$name своим острым взглядом видит всё далеко")
    }
}

class Bear(name: String) : Pet(name = name, speed = 50, maxHealth = 550) {
    val strength: Int = 350

    override fun makeSound() {
        println("$name рычит.")
    }

    override fun describe() {
        super.describe()
        println("У $name силушка богатырская - $strength")
    }
}