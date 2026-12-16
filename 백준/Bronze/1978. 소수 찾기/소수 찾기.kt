import java.util.StringTokenizer
import kotlin.math.sqrt

fun main() {
    val primes = BooleanArray(1001) { true }.apply {
        set(0, false)
        set(1, false)
    }

    val end = sqrt(primes.size.toDouble()).toInt()
    for (i in 2..end) {
        for (j in i + i until primes.size step i) {
            primes[j] = false
        }
    }

    val n = readln().toInt()
    val st = StringTokenizer(readln())
    var count = 0

    repeat(n) {
        val x = st.nextToken().toInt()
        if (primes[x]) {
            ++count
        }
    }

    println(count)
}