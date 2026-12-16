fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val numbers = IntArray(n) { br.readLine().toInt() - 1 }
    val visited = BooleanArray(n)
    val res = mutableListOf<Int>()

    fun dfs(idx: Int, target: Int) {
        if (numbers[idx] == target) {
            res.add(target + 1)
            return
        }

        if (!visited[idx]) {
            visited[idx] = true
            dfs(numbers[idx], target)
            visited[idx] = false
        }
    }

    for (i in 0 until n) {
        dfs(i, i)
    }
    res.add(0, res.size)

    res.forEach { bw.write("$it \n") }

    bw.flush()
    bw.close()
    br.close()
}
