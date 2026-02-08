fun greetPlayer() {
    println("Добро пожаловать в игру!")
}

fun showChatMessage(text: String) {
    println("[Чат]: $text")
}

fun showPlayerData(name: String, health: Int) {
    println("Игрок: $name | Здоровье: $health HP")
}

fun createCharacter(name: String, level: Int = 1, className: String = "Новичок") {
    println("Имя: $name | Уровень: $level | Класс: $className")
}

fun createItem(name: String, price: Int, isMagic: Boolean = false) {
    println("Предмет: $name | Цена: $price${if (isMagic) " (магический)" else ""}")
}

fun upgradeWeapon(weapon: MutableList<String>) {
    weapon.add("Улучшение +1")
}

fun calculateDamage(baseDamage: Int, multiplier: Double): Int {
    return (baseDamage * multiplier).toInt()
}

fun showWarning(message: String) {
    println("ВНИМАНИЕ: $message")
}

fun isPlayerAlive(health: Int): Boolean = health > 0

fun main() {
    greetPlayer()

    showChatMessage("Привет всем!")
    showChatMessage("Готовы к игре?")

    showPlayerData("Aragorn", 100)
    showPlayerData("Legolas", 85)

    createCharacter("Арагорн", 10, "Рыцарь")
    createCharacter("Леголас", 5)
    createCharacter("Гэндальф")

    createItem("Меч", 50)
    createItem(price = 200, name = "Зелье")
    createItem(name = "Посох", isMagic = true, price = 150)

    val sword = mutableListOf("Меч")
    upgradeWeapon(sword)
    println(sword)

    val damage = calculateDamage(baseDamage = 50, multiplier = 1.5)
    println("Нанесён урон: $damage HP")

    showWarning("Низкий уровень здоровья!")

    println(isPlayerAlive(health = 10))
    println(isPlayerAlive(health = 0))
}