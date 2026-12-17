fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    repeat(n) {
        val str = br.readLine()
        var total = 0
        var step = 0

        for (c in str) {
            if (c == 'O') {
                ++step
                total += step
            } else if (c == 'X') {
                step = 0
            }
        }

        bw.write(total.toString())
        bw.newLine()
    }

    bw.flush()
    bw.close()
    br.close()
}