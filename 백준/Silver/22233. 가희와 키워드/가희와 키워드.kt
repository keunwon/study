import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val (n, m) = IntArray(2) { st.nextToken().toInt() }
    val set = HashSet<String>(n  * 2)

    repeat(n) { set.add(br.readLine()) }

    repeat(m) {
        val input = br.readLine()
        var l = 0

        for (r in input.indices) {
            if (input[r] == ',') {
                val word = input.substring(l, r)
                set.remove(word)
                l = r + 1
            }
        }

        val lastWord = input.substring(l)
        set.remove(lastWord)

        bw.write("${set.size}")
        bw.newLine()
    }

    bw.flush()
    br.close()
    bw.close()

}