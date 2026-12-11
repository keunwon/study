class Solution {
    fun solution(N: Int, number: Int): Int {
        val res = dfs(N, number, 0, 0)
        return if (res == 1e9.toInt()) -1 else res
    }

    private fun dfs(n: Int, number: Int, curNum: Int, depth: Int): Int {
        if (depth > 8) {
            return 1e9.toInt()
        }

        if (curNum == number) {
            return depth
        }

        var minRes = 1e9.toInt()
        var tmp = 0

        for (i in 1..8) {
            if (depth + i > 8) {
                break
            }

            tmp = tmp * 10 + n
            minRes = minOf(
                minRes,
                dfs(n, number, curNum + tmp, depth + i),
                dfs(n, number, curNum - tmp, depth + i),
                dfs(n, number, curNum / tmp, depth + i),
                dfs(n, number, curNum * tmp, depth + i),
            )
        }

        return minRes
    }
}