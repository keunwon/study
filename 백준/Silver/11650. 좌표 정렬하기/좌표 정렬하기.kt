import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val arr = Array(n) { IntArray(2) }

    for (i in 0 until n) {
        val st = StringTokenizer(br.readLine())
        val a = st.nextToken().toInt()
        val b = st.nextToken().toInt()

        arr[i][0] = a
        arr[i][1] = b
    }

    arr.sortWith(compareBy({ it[0] }, { it[1] }))

    for ((a, b) in arr) {
        bw.write("$a $b\n")
    }

    bw.flush()
    bw.close()
    br.close()
}