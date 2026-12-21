fun main() {
    val n = readln().toInt()
    var count = 1
    var curNum = 666

    while (n > count) {
        var tmpNum = ++curNum
        var step = 0

        while (tmpNum > 0) {
            if (tmpNum % 10 == 6) {
                if (++step == 3) {
                    ++count
                    break
                }
            } else {
                step = 0
            }
            tmpNum /= 10
        }
    }

    println(curNum)
}