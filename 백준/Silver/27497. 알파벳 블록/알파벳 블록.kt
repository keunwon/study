import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val stack = ArrayDeque<Char>(n)
    val commandStack = ArrayDeque<String>(n)

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        when (st.nextToken()) {
            "1" -> {
                stack.addLast(st.nextToken()[0])
                commandStack.addLast("1")
            }

            "2" -> {
                stack.addFirst(st.nextToken()[0])
                commandStack.addLast("2")
            }

            "3" -> {
                if (commandStack.isEmpty()) {
                    return@repeat
                }

                val pop = commandStack.removeLast()
                if (pop == "1") {
                    stack.removeLast()
                } else if (pop == "2") {
                    stack.removeFirst()
                }
            }
        }
    }

    bw.write(
        if (stack.isEmpty()) "0"
        else stack.joinToString("")
    )

    bw.flush()
    bw.close()
    br.close()
}