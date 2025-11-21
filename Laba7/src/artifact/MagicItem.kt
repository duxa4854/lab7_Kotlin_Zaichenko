package artifact

open class MagicItem(
    val name: String,
    val power: Int,
    val rarity: String
) {
    open fun describe() {
        println("Артефакт: $name, Сила: $power, Редкость: $rarity")
    }

    open fun use(): String {
        return "$name используется с силой $power"
    }
}

class Weapon(
    name: String,
    power: Int,
    rarity: String,
    val damageType: String,
    val isTwoHanded: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        super.describe()
        println("Тип урона: $damageType, Двуручное: ${if (isTwoHanded) "Да" else "Нет"}")
    }

    override fun use(): String {
        return "Наносит $damageType урон силой $power"
    }
}

class Potion(
    name: String,
    power: Int,
    rarity: String,
    val effectDuration: Int,
    val isConsumable: Boolean = true
) : MagicItem(name, power, rarity) {

    override fun describe() {
        super.describe()
        println("Длительность эффекта: $effectDuration сек, Одноразовое: ${if (isConsumable) "Да" else "Нет"}")
    }

    override fun use(): String {
        return if (isConsumable) {
            "Вы выпили $name. Эффект длится $effectDuration секунд"
        } else {
            "Вы используете $name. Зарядов осталось: ∞"
        }
    }
}

class Relic(
    name: String,
    power: Int,
    rarity: String,
    val origin: String,
    var charges: Int
) : MagicItem(name, power, rarity) {

    override fun describe() {
        super.describe()
        println("Происхождение: $origin, Зарядов: $charges")
    }

    override fun use(): String {
        if (charges > 0) {
            charges--
            return "Использована реликвия $name. Осталось зарядов: $charges"
        } else {
            return "Реликвия $name разряжена!"
        }
    }
}