fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val q = ArrayDeque<Int>(n)

    for (i in 1..n) {
        q.addLast(i)
    }

    while (q.size > 1) {
        q.removeFirst()
        q.addLast(q.removeFirst())
    }

    bw.write(q.first().toString())

    bw.flush()
    br.close()
    bw.close()
}