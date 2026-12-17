import java.util.*
import kotlin.math.sqrt

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(readln())
    val m = st.nextToken().toInt()
    val n = st.nextToken().toInt()
    val primes = BooleanArray(n + 1) { true }.apply {
        set(0, false)
        set(1, false)
    }

    val end = sqrt(n.toDouble()).toInt()
    for (i in 2..end) {
        for (j in i + i until primes.size step i) {
            primes[j] = false
        }
    }

    for (i in m..n) {
        if (primes[i]) {
            bw.write(i.toString())
            bw.newLine()
        }
    }

    bw.flush()
    bw.close()
    br.close()
}