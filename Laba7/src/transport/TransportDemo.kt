package transport
fun main() {
    val transports = listOf<Transport>(
        Horse(),
        Dragon(name = "Огнедышащий дракон"),
        Boat(name = "Боевой корабль", capacity = 20),
        Teleport()
    )

    println("=== Система средневекового транспорта ===\n")

    for (transport in transports) {
        transport.describe()
        transport.move()
        transport.specialAbility()
        println()
    }
}