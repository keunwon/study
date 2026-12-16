import java.util.StringTokenizer

fun main() {
    val t = readln().toInt()
    repeat(t) {
        val st = StringTokenizer(readln())
        val a = st.nextToken().toInt()
        val b = st.nextToken().toInt()

        println(a + b)
    }
}