import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val stack = Stack<Int>()
    val numbers = IntArray(n) { br.readLine().toInt() }
    var idx = 0
    val sb = StringBuilder()

    for (i in 1..n) {
        if (numbers[idx] >= i) {
            stack.push(i)
            sb.append("+\n")
        }

        while (stack.isNotEmpty() && stack.peek() == numbers[idx]) {
            stack.pop()
            sb.append("-\n")
            ++idx
        }
    }

    bw.write(
        if (stack.isEmpty()) sb.toString() else "NO\n"
    )

    bw.flush()
    bw.close()
    br.close()
}