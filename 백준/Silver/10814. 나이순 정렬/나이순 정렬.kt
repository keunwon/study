import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val list = Array(n) {
        val st = StringTokenizer(br.readLine())
        Pair(st.nextToken().toInt(), st.nextToken())
    }

    list.sortBy { it.first }

    for (pair in list) {
        bw.write("${pair.first} ${pair.second}\n")
    }

    bw.flush()
    bw.close()
    br.close()
}