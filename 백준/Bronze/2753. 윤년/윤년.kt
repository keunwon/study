fun main() {
    val n = readln().toInt()

    println(
        if ((n % 4 == 0 && n % 100 != 0) || n % 400 == 0) 1
        else 0
    )
}