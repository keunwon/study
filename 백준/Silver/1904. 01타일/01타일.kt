fun main() {
    val n = readln().toInt()
    val dp = IntArray(n + 2).apply {
        this[1] = 1
        this[2] = 2
    }

    for (i in 3..n) {
        dp[i] = (dp[i - 2] + dp[i - 1]) % 15746
    }

    println(dp[n])
}