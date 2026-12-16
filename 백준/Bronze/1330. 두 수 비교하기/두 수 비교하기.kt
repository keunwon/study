fun main() {
    val (a, b) = readln().split(" ").map { it.toDouble() }
    println(
        when {
            a > b -> ">"
            a < b -> "<"
            else -> "=="
        }
    )
}