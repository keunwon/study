fun main() {
    val n = readln().toInt()

    for (i in 1..n) {
        var tmp = i
        var sum = 0

        while (tmp > 0) {
            val pop = tmp % 10
            sum += pop
            tmp /= 10
        }

        if (i + sum == n) {
            println(i)
            return
        }
    }

    println(0)
}