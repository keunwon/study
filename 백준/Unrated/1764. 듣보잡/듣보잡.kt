fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val (n, m) = br.readLine().split(" ").map { it.toInt() }
    val set = HashSet<String>(n * 2)

    repeat(n) {
        val key = br.readLine()
        set.add(key)
    }

    var count = 0
    val list = ArrayList<String>(n)
    repeat(m) {
        val input = br.readLine()
        if (set.contains(input)) {
            ++count
            list.add(input)
        }
    }

    bw.write(count.toString())
    bw.newLine()

    list.sort()
    for (s in list) {
        bw.write(s)
        bw.newLine()
    }

    bw.flush()
    bw.close()
    br.close()
}