import kotlin.math.pow

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val str = br.readLine()
    var hash = 0L

    for (i in 0 until n) {
        val digit = str[i] - 'a' + 1
        hash += digit * 31.0.pow(i).toLong()
    }

    bw.write(hash.toString())

    bw.flush()
    bw.close()
    br.close()
}