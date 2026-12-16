import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val st = StringTokenizer(br.readLine())
    val n = st.nextToken().toInt()
    val k = st.nextToken().toInt()
    val medals = Array(n) { IntArray(4) }
    var targetIdx = -1

    for (i in 0 until n) {
        val st = StringTokenizer(br.readLine())
        for (j in 0 until 4) {
            medals[i][j] = st.nextToken().toInt()
        }

        if (targetIdx == -1 && medals[i][0] == k) {
            targetIdx = i
        }
    }

    val targetArr = medals[targetIdx]
    var rank = 1

    for (i in 0 until n) {
        if (targetIdx == i) {
            continue
        }

        val medal = medals[i]
        for (j in 1 until 4) {
            if (medal[j] > targetArr[j]) {
                ++rank
                break
            } else if (medal[j] < targetArr[j]) {
                break
            }
        }
    }

    bw.write(rank.toString())
    bw.newLine()

    bw.flush()
    br.close()
    bw.close()
}
