fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val str = br.readLine()
    var hash = 0L
    var pow = 1L
    val m = 1234567891

    for (i in 0 until n) {
        val digit = str[i] - 'a' + 1

        hash += digit * pow
        hash %= m
        pow = (pow * 31) % m
    }

    bw.write(hash.toString())

    bw.flush()
    bw.close()
    br.close()
}