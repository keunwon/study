fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    repeat(n) {
        val str = br.readLine()
        if (str.length % 2 == 1) {
            bw.write("NO\n")
            return@repeat
        }

        var count = 0

        for (c in str) {
            if (c == '(') {
                ++count
            } else if (count > 0) {
                --count
            } else {
                count = -1
                break
            }
        }

        bw.write(if (count == 0) "YES\n" else "NO\n")
    }

    bw.flush()
    bw.close()
    br.close()
}