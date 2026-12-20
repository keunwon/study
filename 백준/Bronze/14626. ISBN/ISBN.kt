fun main() {
    val str = readln()
    var sum = 0
    var index = -1

    for (i in str.indices) {
        val c = str[i]

        if (c == '*') {
            index = i
        } else {
            var digit = c - '0'
            if (i % 2 == 1) {
                digit *= 3
            }
            sum += digit
        }
    }

    val w = if (index % 2 == 1) 3 else 1
    for (i in 0..9) {
        if ((sum + i * w) % 10 == 0) {
            println(i)
            break
        }
    }
}
