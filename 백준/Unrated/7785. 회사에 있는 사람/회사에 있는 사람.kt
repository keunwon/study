import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val set = HashSet<String>(n * 2)

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        val name = st.nextToken()
        val behavior = st.nextToken()

        when (behavior) {
            "enter" -> set.add(name)
            "leave" -> set.remove(name)
        }
    }

    val list = ArrayList(set).apply { sortDescending() }
    for (x in list) {
        bw.write("$x\n")
    }

    bw.flush()
    bw.close()
    br.close()
}