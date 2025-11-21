package artifact

import artifact.artifact.MagicItem
import artifact.artifact.Potion
import artifact.artifact.Relic
import artifact.artifact.Weapon

fun main() {
    val artifacts = listOf<MagicItem>(
        Weapon(
            name = "Меч Вечной Ночи",
            power = 85,
            rarity = "Epic",
            damageType = "Тьма",
            isTwoHanded = true
        ),
        Potion(
            name = "Эликсир Жизни",
            power = 50,
            rarity = "Rare",
            effectDuration = 60,
            isConsumable = true
        ),
        Relic(
            name = "Око Дракона",
            power = 100,
            rarity = "Legendary",
            origin = "Драконий культ",
            charges = 3
        ),
        Weapon(
            name = "Ледяной Кинжал",
            power = 45,
            rarity = "Rare",
            damageType = "Лёд",
            isTwoHanded = false
        )
    )

    for (artifact in artifacts) {
        artifact.describe()
        println("Использование: ${artifact.use()}")
        println()
    }


}