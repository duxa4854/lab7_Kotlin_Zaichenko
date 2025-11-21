package world

open class Mission(
    val title: String,
    val reward: Int
) {
    open fun describe() {
        println("Миссия: $title, Награда: $reward монет")
    }

    fun isHighReward(): Boolean {
        return reward > 1000
    }
}

class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String
) : Mission(title, reward) {

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
    }

    fun goldPerHour(): Int {
        require(duration >= 0) { "Длительность не может быть отрицательной!" }
        return if (duration == 0) 0 else reward / duration
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }
}

class Contract(
    title: String,
    val clientName: String,
    val taskDescription: String,
    reward: Int,
    val isUrgent: Boolean = false
) : Mission(title, reward) {

    override fun describe() {
        println("Контракт от $clientName: $taskDescription (${if (isUrgent) "СРОЧНО" else "Обычный"}), награда: $reward")
    }
}

class SpecialOperation(
    title: String,
    reward: Int,
    val requiredClearance: Int,
    val isCovert: Boolean
) : Mission(title, reward) {

    override fun describe() {
        println("Спецоперация '$title'. Уровень допуска: $requiredClearance, режим: ${if (isCovert) "Секретно" else "Открыто"}, награда: $reward")
    }

    fun showReward() {
        println("Требуемый допуск: $requiredClearance")
        println("Режим секретности: ${if (isCovert) "Совершенно секретно" else "Обычный"}")
    }
}