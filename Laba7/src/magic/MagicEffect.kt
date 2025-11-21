package magic

open class MagicEffect(
    val name: String,
    val symbol: String,
    val duration: Int
)

class Spell(
    name: String,
    val width: Int = 0,
    val height: Int = 0,
    symbol: String
) : MagicEffect(name, symbol, duration = 10)

class InstantSpell(
    name: String,
    symbol: String,
    val power: Int
) : MagicEffect(name, symbol, duration = 0)