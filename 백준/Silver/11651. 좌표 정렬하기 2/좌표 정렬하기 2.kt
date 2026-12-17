import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val arr = Array(n) {
        val st = StringTokenizer(br.readLine())
        intArrayOf(st.nextToken().toInt(), st.nextToken().toInt())
    }

    arr.sortWith(compareBy({ it[1] }, { it[0] }))

    for ((a, b) in arr) {
        bw.write("$a $b\n")
    }

    bw.flush()
    bw.close()
    br.close()
}