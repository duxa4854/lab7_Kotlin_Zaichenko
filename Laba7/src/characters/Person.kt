package characters

fun main() {
    val blacksmith = NPC(name = "Кузнец Ульфрик", hasQuest = true)
    println(blacksmith.giveQuest())
    blacksmith.trade()


    val dragon = Boss(
        name = "Алдуин",
        hp = 500,
        element = "Огонь",
        phaseCount = 4,
        isFinalBoss = true
    )
    dragon.startPhase(phaseNumber = 2)
    println(dragon.dropLoot())
    dragon.takeDamage(amount = 150)



    val enemy: GameCharacter = Enemy(name = "Джин", hp = 100)
    val hero: GameCharacter = Hero(name = "Наруто")
    val npc: GameCharacter = NPC(name = "Торговец")


    println("Имя врага: ${enemy.name}")


    (enemy as Enemy).takeDamage(amount = 20)


    if (npc is NPC) {
        npc.trade()
    }
}