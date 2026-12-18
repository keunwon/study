import java.util.*

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val map = mutableMapOf(
        "STRAWBERRY" to 0,
        "BANANA" to 0,
        "LIME" to 0,
        "PLUM" to 0,
    )
    val n = br.readLine().toInt()

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        val fruit = st.nextToken()
        val x = st.nextToken().toInt()
        map[fruit] = map.getOrDefault(fruit, 0) + x
    }

    var valid = false
    for ((_, x) in map) {
        if (x == 5) {
            bw.write("YES")
            valid = true
            break
        }
    }

    if (!valid) {
        bw.write("NO")
    }

    bw.flush()
    bw.close()
    br.close()
}