import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val people = Array(n) {
        val st = StringTokenizer(br.readLine())
        intArrayOf(st.nextToken().toInt(), st.nextToken().toInt())
    }
    val rank = IntArray(n) { 1 }

    for (i in 0 until n) {
        val p1 = people[i]
        for (j in 0 until n) {
            val p2 = people[j]
            if (p2[0] > p1[0] && p2[1] > p1[1]) {
                ++rank[i]
            }
        }
    }

    bw.write(rank.joinToString(" "))

    bw.flush()
    bw.close()
    br.close()
}