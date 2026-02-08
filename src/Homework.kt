fun displayGameLogo() {
    println("=== EPIC QUEST ===")
}

fun showEnemyInfo(name: String, level: Int) {
    println("Враг: $name (Уровень: $level)")
}

fun createEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
    println("Враг: $name (Здоровье: $health HP${if (isBoss) " | БОСС!" else ""})")
}

fun createCustomEnemies() {
    createEnemy("Гоблин", 300, false)
    createEnemy("Король Тьмы", 500, true)
}

fun calculateExperience(level: Int): Int {
    return level * 1000
}

fun checkItemInInventory(item: String): Boolean {
    val inventory = listOf("Меч", "Щит", "Лук", "Броня", "Ключ")
    return item in inventory
}

fun castRandomSpell() {
    println("Каст случайного заклинания!")
}

fun castSpecificSpell(spell: String) {
    println("Каст заклинания $spell!")
}

fun castSpellWithPower(spell: String, power: Int) {
    println("Каст $spell с силой $power!")
}

fun createSimpleWeapon(name: String): String {
    return "Оружие: $name"
}

fun createWeaponWithDamage(name: String, damage: Int): String {
    return "Оружие: $name (Урон: $damage)"
}

fun createWeaponByType(damage: Int, isMagic: Boolean): String {
    val type = if (isMagic) "Магическое" else "Обычное"
    return "$type оружие (Урон: $damage)"
}

fun healDefault() {
    println("Лечение: +10 HP")
}

fun healCustom(amount: Int) {
    println("Лечение: +$amount HP")
}

fun healWithSource(amount: Int, isPotion: Boolean) {
    if (isPotion) {
        println("Выпито зелье (+$amount HP)")
    } else {
        println("Заклинание лечения (+$amount HP)")
    }
}

fun main() {
    displayGameLogo()
    displayGameLogo()

    showEnemyInfo("Гоблин", 5)
    showEnemyInfo("Орк", 12)

    createEnemy("Скелет")
    createEnemy("Дракон", isBoss = true)

    createCustomEnemies()

    val xpForLevel5 = calculateExperience(5)
    println("Опыт для 5 уровня: $xpForLevel5 XP")

    println("Меч в инвентаре: ${checkItemInInventory("Меч")}")
    println("Зелье в инвентаре: ${checkItemInInventory("Зелье")}")

    castRandomSpell()
    castSpecificSpell("Огненный шар")
    castSpellWithPower("Ледяная стрела", 50)

    println(createSimpleWeapon("Меч"))
    println(createWeaponWithDamage("Секира", 25))
    println(createWeaponByType(30, true))
    println(createWeaponByType(15, false))

    healDefault()
    healCustom(25)
    healWithSource(50, true)
    healWithSource(30, false)
}