package characters

open class GameCharacter(
    val name: String,
    var hp: Int,
    val element: String = "Нейтральный"
)

open class Enemy(
    name: String,
    hp: Int = 100,
    element: String = "Неизвестный"
) : GameCharacter(name, hp, element) {

    fun takeDamage(amount: Int) {
        hp -= amount
        println("$name получает $amount урона!")
        println("Осталось HP врага: $hp")
    }
}

class Hero(
    name: String,
    var gender: String = "Неизвестный",
    var role: String = "Неизвестный",
    var level: Int = 0,
    element: String = "Неизвестный",
    hp: Int = 100,
    var mp: Int = 100,
    val experience: Int = 0
) : GameCharacter(name, hp, element)

class NPC(
    name: String,
    hp: Int = 100,
    element: String = "Нейтральный",
    val faction: String = "Городские жители",
    val hasQuest: Boolean = false
) : GameCharacter(name, hp, element) {

    fun giveQuest(): String {
        return if (hasQuest) {
            "$name предлагает вам квест"
        } else {
            "$name не имеет заданий для вас"
        }
    }

    fun trade() {
        println("$name открыл торговлю")
    }
}

class Boss(
    name: String,
    hp: Int,
    element: String,
    val phaseCount: Int = 3,
    val isFinalBoss: Boolean = false
) : Enemy(name, hp, element) {

    fun dropLoot(): String {
        return if (isFinalBoss) {
            "Легендарные предметы"
        } else {
            "Эпические предметы"
        }
    }

    fun startPhase(phaseNumber: Int) {
        require(phaseNumber in 1..phaseCount) { "Неверный номер фазы" }
        println("$name активирует фазу $phaseNumber!")
    }
}