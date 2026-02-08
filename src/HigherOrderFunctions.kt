fun applyEffect(effect: (Int) -> Int) {
    val health = 100
    println("Новое здоровье: ${effect(health)}")
}

fun onEvent(eventType: String, action: (String) -> Unit) {
    println("Событие: $eventType")
    action(eventType)
}

fun createCounter(): () -> Int {
    var count = 0
    return { ++count }
}

fun main() {
    applyEffect { it + 20 }
    applyEffect { it - 50 }

    onEvent(eventType = "Дождь") { println("Игрок получает эффект 'Мокрый'") }
    onEvent(eventType = "Пожар") { println("Игрок получает урон от огня") }

    val kills = createCounter()
    println(kills())
    println(kills())
    println(kills())

    val anotherCounter = createCounter()
    println(anotherCounter())
    println(anotherCounter())
}