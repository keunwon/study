fun main() {
    val n = readln().toInt()
    val dp = IntArray(n + 1)

    for (i in 2..n) {
        var min = dp[i - 1] + 1

        if (i % 2 == 0) {
            min = minOf(min, dp[i / 2] + 1)
        }
        if (i % 3 == 0) {
            min = minOf(min, dp[i / 3] + 1)
        }

        dp[i] = min
    }

    println(dp[n])
}