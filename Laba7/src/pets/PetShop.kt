package pets

fun main() {
    val pets = listOf<Pet>(
        Wolf(name = "Фенрир"),
        Cat(name = "Мурзик"),
        Eagle(name = "Скайвинд"),
        Bear(name = "Балу")
    )

    for (pet in pets) {
        pet.describe()
        pet.makeSound()
        println()
    }
}