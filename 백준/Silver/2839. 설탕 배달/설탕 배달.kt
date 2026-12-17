fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var n = br.readLine().toInt()
    var res = 0

    while (n >= 0) {
        if (n % 5 == 0) {
            res += n / 5
            n = 0
            break
        }

        n -= 3
        ++res
    }

    bw.write(if (n == 0) "$res" else "-1")

    bw.flush()
    bw.close()
    br.close()
}