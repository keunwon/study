import java.util.*

fun main() {
    val n = readln().toInt()
    val st = StringTokenizer(readln())

    var min = st.nextToken().toInt()
    var max = min

    while (st.hasMoreTokens()) {
        val x = st.nextToken().toInt()

        min = minOf(min, x)
        max = maxOf(max, x)
    }

    println("$min $max")
}