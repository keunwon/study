import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val input = br.readLine()
    val n = br.readLine().toInt()

    val left = Stack<Char>()
    val right = Stack<Char>()

    for (c in input) {
        left.push(c)
    }

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        when (st.nextToken()) {
            "L" -> {
                if (left.isNotEmpty()) {
                    right.push(left.pop())
                }
            }

            "D" -> {
                if (right.isNotEmpty()) {
                    left.push(right.pop())
                }
            }

            "B" -> {
                if (left.isNotEmpty()) {
                    left.pop()
                }
            }

            "P" -> {
                val x = st.nextToken()[0]
                left.push(x)
            }
        }
    }

    val sb = StringBuilder(left.size + right.size)

    for (c in left) {
        sb.append(c)
    }

    while (right.isNotEmpty()) {
        sb.append(right.pop())
    }

    bw.write(sb.toString())
    bw.flush()

    bw.close()
    br.close()
}