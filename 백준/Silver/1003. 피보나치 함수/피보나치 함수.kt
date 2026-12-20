fun main() {
    val dp = Array(41) { intArrayOf(1e9.toInt(), 1e9.toInt()) }.apply {
        this[0][0] = 1
        this[0][1] = 0
        this[1][0] = 0
        this[1][1] = 1
    }

    for (i in 2..40) {
        dp[i][0] = dp[i - 1][0] + dp[i - 2][0]
        dp[i][1] = dp[i - 1][1] + dp[i - 2][1]
    }

    val t = readln().toInt()
    val sb = StringBuilder()
    repeat(t) {
        val x = readln().toInt()
        sb.append("${dp[x][0]} ${dp[x][1]}\n")
    }

    println(sb.toString())
}