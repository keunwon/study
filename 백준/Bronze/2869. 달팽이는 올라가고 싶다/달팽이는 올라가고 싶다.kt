fun main() {
    val (a, b, v) = readln().split(" ").map { it.toInt() }
    val res = (v - b - 1) / (a - b) + 1
    println(res)
}