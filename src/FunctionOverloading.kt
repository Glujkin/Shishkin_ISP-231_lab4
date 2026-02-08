fun sum(a: Int, b: Int): Int = a + b
fun sum(a: Double, b: Double): Double = a + b
fun sum(a: Int, b: Int, c: Int): Int = a + b + c
fun sum(a: String, b: String): String = a + b
fun sum(a: Int, b: Double): Double = a + b

fun attack() {
    println("Атака по воздуху!")
}

fun attack(enemy: String) {
    println("Атакован $enemy!")
}

fun attack(enemy: String, damage: Int) {
    println("Атакован $enemy с уроном $damage HP!")
}

fun attack(targetId: Int) {
    println("Атакован враг с ID $targetId!")
}


fun usePotionHealing(name: String, power: Int) {
    println("Использовано $name (+$power HP)")
}

fun usePotionMana(power: Int, name: String) {
    println("Использовано $name (+$power MP)")
}


fun usePotion(name: String, power: Int, isManaPotion: Boolean = false) {
    if (isManaPotion) {
        println("Использовано $name (+$power MP)")
    } else {
        println("Использовано $name (+$power HP)")
    }
}

fun main() {
    println(sum(5, 3))
    println(sum(2.5, 3.7))
    println(sum(1, 2, 3))
    println(sum("Hello", "World"))
    println(sum(10, 3.5))

    attack()
    attack("Гоблин")
    attack("Дракон", 50)
    attack(1001)


    usePotionHealing(name = "Лечебное", power = 50)
    usePotionMana(power = 30, name = "Магическое")


    usePotion(name = "Лечебное", power = 50)
    usePotion(name = "Магическое", power = 30, isManaPotion = true)
}