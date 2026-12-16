fun main() {
    val n = readln().toInt()
    val len = n / 4
    val sb = StringBuilder(len * 5 + 3)

    repeat(len) {
        sb.append("long ")
    }
    sb.append("int")

    println(sb.toString())
}