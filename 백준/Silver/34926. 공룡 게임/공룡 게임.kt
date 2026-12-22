import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val k = st.nextToken().toInt()
    val str = br.readLine()
    val dp = IntArray(n + 1) { 1e9.toInt() }.apply { set(0, 0) }

    for (i in 1..n) {
        val c = str[i - 1]
        if (c == '#') {
            continue
        }

        dp[i] = minOf(dp[i], dp[i - 1])

        if (i + k <= n && str[i + k - 1] != '#') {
            dp[i + k] = minOf(dp[i + k], dp[i] + 1)
        }
    }

    println(if (dp[n] >= 1e9.toInt()) "NO" else "YES")
}