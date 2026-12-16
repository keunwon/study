fun main() {
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()
    val str = (a * b * c).toString()
    val numbers = IntArray(10)

    for (ch in str) {
        ++numbers[ch - '0']
    }

    for (i in 0..9) {
        println(numbers[i])
    }
}