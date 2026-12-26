fun main() {
    val n = readln().toInt()
    val dp = IntArray(n + 3).apply {
        set(1, 1)
        set(2, 2)
    }

    for (i in 3..n) {
        dp[i] = (dp[i - 2] + dp[i - 1]) % 10_007
    }

    println(dp[n])
}