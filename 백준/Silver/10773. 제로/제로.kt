fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val stk = ArrayDeque<Int>()
    var res = 0

    repeat(n) {
        val x = br.readLine().toInt()

        if (x == 0) {
            if (stk.isNotEmpty()) {
                res -= stk.removeLast()
            }
        } else {
            res += x
            stk.addLast(x)
        }
    }

    bw.write(res.toString())

    bw.flush()
    bw.close()
    br.close()
}