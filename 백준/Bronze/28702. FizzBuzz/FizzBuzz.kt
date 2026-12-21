fun main() {
    var nextNum = 0
    for (i in 0 until 3) {
        val input = readln()
        if (input[0] != 'F' && input[0] != 'B') {
            nextNum = input.toInt() + (3 - i)
        }
    }

    println(
        if (nextNum % 15 == 0) {
            "FizzBuzz"
        } else if (nextNum % 5 == 0) {
            "Buzz"
        } else if (nextNum % 3 == 0) {
            "Fizz"
        } else {
            nextNum
        }
    )
}