import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val set = HashSet<Int>(n).apply {
        val st = StringTokenizer(br.readLine())
        while (st.hasMoreTokens()) {
            add(st.nextToken().toInt())
        }
    }

    val m = br.readLine().toInt()
    val st = StringTokenizer(br.readLine())

    repeat(m) {
        val x = st.nextToken().toInt()
        bw.write(if (set.contains(x)) "1\n" else "0\n")
    }

    bw.flush()
    bw.close()
    br.close()
}