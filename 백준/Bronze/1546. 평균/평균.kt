import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val st = StringTokenizer(br.readLine())
    val numbers = IntArray(n)
    var max = -1

    for (i in 0 until n) {
        numbers[i] = st.nextToken().toInt()
        max = maxOf(max, numbers[i])
    }

    var total = 0.0
    for (num in numbers) {
        total += (num.toDouble() / max) * 100
    }

    val res = total / n
    bw.write(res.toString())

    bw.flush()
    bw.close()
    br.close()
}