import java.util.StringTokenizer

fun main() {
    val st = StringTokenizer(readln())
    val n = st.nextToken().toInt()
    val k = st.nextToken().toInt()
    val q = ArrayDeque<Int>(n)

    for (i in 1..n) {
        q.addLast(i)
    }

    val res = IntArray(n)
    var rIdx = 0

    while (q.isNotEmpty()) {
        repeat(k - 1) { q.addLast(q.removeFirst()) }
        res[rIdx++] = q.removeFirst()
    }

    println(res.joinToString(", ", "<", ">"))
}