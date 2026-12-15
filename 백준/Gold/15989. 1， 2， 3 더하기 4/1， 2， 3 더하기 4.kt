fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val dp = IntArray(10_001) { 1 }

    for (i in 2 until dp.size) {
        dp[i] += dp[i - 2]
    }

    for (i in 3 until dp.size) {
        dp[i] += dp[i - 3]
    }

    val t = br.readLine().toInt()
    repeat(t) {
        val n = br.readLine().toInt()
        bw.write(dp[n].toString())
        bw.newLine()
    }

    bw.flush()
    br.close()
    bw.close()
}
