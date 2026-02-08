fun main() {
    val greet = fun(name: String) {
        println("Привет, $name!")
    }
    greet("Игрок")

    val sum1 = fun(a: Int, b: Int): Int = a + b
    println(sum1(10, 15))

    val hello = { println("Hello Kotlin") }
    hello()

    val attack = { enemy: String -> println("Атакован $enemy!") }
    attack("Гоблин")

    val calculateDamage = { base: Int, multiplier: Double -> (base * multiplier).toInt() }
    println("Урон: ${calculateDamage(10, 1.5)}")

    val sum2 = { x: Int, y: Int -> x + y }
    val sum3: (Int, Int) -> Int = { x, y -> x + y }

    val numbers = listOf(1, 2, 3, 4, 34, 56, 67, 89, 10, 23)
    val evenNumbers = numbers.filter { it % 2 == 0 }
    println(evenNumbers)

    val doubled = numbers.map { it * 2 }
    println(doubled)
}