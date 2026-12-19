import java.util.*

fun main() {
    val t = readln().toInt()
    repeat(t) { _ ->
        var st = StringTokenizer(readln())
        val n = st.nextToken().toInt()
        val m = st.nextToken().toInt()

        st = StringTokenizer(readln())
        val deque = ArrayDeque<Pair<Int, Int>>(n)
        val pq = PriorityQueue<Int>(compareByDescending { it })

        for (i in 0 until n) {
            val x = st.nextToken().toInt()
            deque.addLast(i to x)
            pq.offer(x)
        }

        var count = 0
        loop@ while (pq.isNotEmpty()) {
            val max = pq.poll()

            while (deque.isNotEmpty()) {
                if (deque.first.second == max) {
                    ++count

                    val pair = deque.removeFirst()
                    if (pair.first == m) {
                        break@loop
                    }
                    break
                } else {
                    deque.addLast(deque.removeFirst())
                }
            }
        }

        println(count)
    }
}