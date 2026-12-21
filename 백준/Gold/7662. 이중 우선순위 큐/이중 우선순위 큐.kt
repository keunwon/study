import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val t = br.readLine().toInt()

    repeat(t) {
        val n = br.readLine().toInt()
        val map = TreeMap<Int, Int>()

        repeat(n) {
            val st = StringTokenizer(br.readLine())
            val command = st.nextToken()
            val x = st.nextToken().toInt()

            if (command == "I") {
                map.merge(x, 1, Int::plus)
            } else if (command == "D" && map.isNotEmpty()) {
                val entry = if (x == 1) map.lastEntry() else map.firstEntry()

                if (entry.value == 1) {
                    map.remove(entry.key)
                } else {
                    map[entry.key] = entry.value - 1
                }
            }
        }

        println(
            if (map.isEmpty()) "EMPTY"
            else "${map.lastKey()} ${map.firstKey()}"
        )
    }
}