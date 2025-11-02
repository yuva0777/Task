fun main() {
    val number: Array<Int> = arrayOf(1, 2, 3, 4, 5)
    val mixedarray = arrayOf("hello", 10, true)

    println("first number: ${number[0]}, mixed array: ${mixedarray.joinToString()}")
    println(number[3])
}
