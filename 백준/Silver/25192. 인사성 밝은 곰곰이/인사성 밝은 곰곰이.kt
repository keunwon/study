import kotlin.math.ceil

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val set = HashSet<String>(ceil((n / 0.75f)).toInt())
    var res = 0

    repeat(n) {
        val str = br.readLine()
        if (str == "ENTER") {
            set.clear()
        } else if (set.add(str)) {
            ++res
        }
    }

    bw.write(res.toString())
    bw.flush()

    bw.close()
    br.close()
}