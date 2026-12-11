import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    while (true) {
        val input = br.readLine()
        val st = StringTokenizer(input)
        val (a, b, c) = IntArray(3) { st.nextToken().toInt() }.apply { sort() }

        if (a == 0 && b == 0 && c == 0) {
            break
        }

        if (c >= a + b) {
            bw.write("Invalid")
        } else {
            bw.write(
                when {
                    a == b && b == c -> "Equilateral"
                    a == b || b == c || a == c -> "Isosceles"
                    else -> "Scalene"
                }
            )
        }
        bw.newLine()
    }

    bw.flush()
    br.close()
    bw.close()
}