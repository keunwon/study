import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val d = st.nextToken().toInt()

    val dist = IntArray(10_001) { 1e9.toInt() }.apply { this[0] = 0 }
    val shortcut = Array(n) {
        val st = StringTokenizer(br.readLine())
        Triple(st.nextToken().toInt(), st.nextToken().toInt(), st.nextToken().toInt())
    }.apply {
        sortWith(compareBy({ it.first }, { it.second }))
    }
    var pos = 0
    var curD = 0


    while (curD < d) {
        if (pos == shortcut.size) {
            ++curD
            dist[curD] = minOf(dist[curD], dist[curD - 1] + 1)
            continue
        }

        val (ps, pe, pd) = shortcut[pos]
        if (curD == ps) {
            dist[pe] = minOf(dist[pe], dist[ps] + pd)
            ++pos
        } else {
            ++curD
            dist[curD] = minOf(dist[curD], dist[curD - 1] + 1)
        }
    }

    bw.write(dist[d].toString())

    bw.flush()
    br.close()
    bw.close()
}