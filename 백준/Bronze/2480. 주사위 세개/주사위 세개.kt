import java.util.StringTokenizer

fun main() {
    val st = StringTokenizer(readln())
    val (a, b, c) = IntArray(3) { st.nextToken().toInt() }

    println(
        if (a == b && b == c) {
            10_000 + a * 1_000
        } else if (a == b || a == c) {
            1_000 + a * 100
        } else if (b == c) {
            1_000 + b * 100
        } else {
            maxOf(a, b, c) * 100
        }
    )
}