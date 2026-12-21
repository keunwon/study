import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val a = st.nextToken().toInt()
    val b = st.nextToken().toInt()
    val countMap1 = HashMap<Int, Int>(a)
    val countMap2 = HashMap<Int, Int>(b)

    st = StringTokenizer(br.readLine())
    repeat(a) {
        val x = st.nextToken().toInt()
        countMap1.merge(x, 1, Int::plus)
    }

    st = StringTokenizer(br.readLine())
    repeat(b) {
        val x = st.nextToken().toInt()
        countMap2.merge(x, 1, Int::plus)
    }

    var res = 0
    for ((key, value) in countMap1) {
        val count = countMap2.getOrDefault(key, 0)
        res += maxOf(value - count, 0)
    }

    for ((key, value) in countMap2) {
        val count = countMap1.getOrDefault(key, 0)
        res += maxOf(value - count, 0)
    }

    bw.write(res.toString())
    bw.flush()

    bw.close()
    br.close()
}