import java.util.StringTokenizer

fun main() {
    val n = readln().toInt()
    val countMap = HashMap<Int, Int>(n * 2).apply {
        val st = StringTokenizer(readln())
        repeat(n) {
            val key = st.nextToken().toInt()
            merge(key, 1, Int::plus)
        }
    }
    val m = readln().toInt()
    val st = StringTokenizer(readln())

    repeat(m) {
        val key = st.nextToken().toInt()
        val count = countMap.getOrDefault(key, 0)
        print("$count ")
    }
}