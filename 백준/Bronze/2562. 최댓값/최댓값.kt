fun main() {
    var max = readln().toInt()
    var order = 1

    for (i in 2..9) {
        val x = readln().toInt()
        if (x > max) {
            max = x
            order = i
        }
    }

    println(max)
    println(order)
}