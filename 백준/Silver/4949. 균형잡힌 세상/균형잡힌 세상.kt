fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val stack = ArrayDeque<Char>()
    loop@ while (true) {
        val str = br.readLine()
        if (str == ".") {
            break
        }

        stack.clear()

        for (c in str) {
            when (c) {
                '(' -> stack.addLast(')')

                '[' -> stack.addLast(']')

                ')', ']' -> {
                    if (stack.isNotEmpty() && stack.last() == c) {
                        stack.removeLast()
                    } else {
                        bw.write("no\n")
                        continue@loop
                    }
                }
            }
        }

        bw.write(if (stack.isEmpty()) "yes\n" else "no\n")
    }

    bw.flush()
    bw.close()
    br.close()
}