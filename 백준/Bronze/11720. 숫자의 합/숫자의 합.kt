fun main() {
    val n = readln().toInt()
    val str = readln()
    var sum = 0

    for (c in str) {
        sum += c - '0'
    }
    println(sum)
}