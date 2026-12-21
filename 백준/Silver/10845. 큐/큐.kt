import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val sb = StringBuilder()
    val q = MyQueue()

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        val command = st.nextToken()

        when (command) {
            "push" -> {
                val x = st.nextToken().toInt()
                q.push(x)
            }

            "pop" -> sb.append(q.pop()).append(System.lineSeparator())

            "size" -> sb.append(q.size).append(System.lineSeparator())

            "empty" -> sb.append(q.empty()).append(System.lineSeparator())

            "front" -> sb.append(q.front()).append(System.lineSeparator())

            "back" -> sb.append(q.back()).append(System.lineSeparator())
        }
    }

    bw.write(sb.toString())
    bw.flush()
    bw.close()
    br.close()
}

class MyQueue {
    var head: Node? = null
    var tail: Node? = null
    var size = 0

    fun push(x: Int) {
        if (empty() == 1) {
            head = Node(x, null)
            tail = head
        } else {
            val node = Node(x, null)
            tail!!.next = node
            tail = node
        }
        ++size
    }

    fun pop(): Int {
        return if (empty() == 1) {
            -1
        } else {
            --size
            val x = head!!.x
            head = head!!.next
            x
        }
    }

    fun size(): Int = size

    fun empty(): Int = if (size() == 0) 1 else 0

    fun front(): Int = if (empty() == 1) -1 else head!!.x

    fun back(): Int = if (empty() == 1) -1 else tail!!.x

    class Node(val x: Int, var next: Node? = null)
}