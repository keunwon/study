import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val sizes = run {
        val st = StringTokenizer(br.readLine())
        IntArray(6) { st.nextToken().toInt() }
    }
    val (t, p) = br.readLine().split(" ").map { it.toInt() }

    val sum = sizes.sumOf { size -> (size + t - 1) / t }
    bw.write("$sum\n")

    bw.write("${n / p} ${n % p}\n")

    bw.flush()
    bw.close()
    br.close()
}