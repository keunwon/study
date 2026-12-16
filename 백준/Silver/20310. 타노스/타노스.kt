fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var oneCount = 0
    var zeroCount = 0
    val s = br.readLine()

    for (c in s) {
        when (c) {
            '0' -> ++zeroCount
            '1' -> ++oneCount
        }
    }

    val sb = StringBuilder(oneCount + zeroCount)
    sb.append("0".repeat(zeroCount / 2))
    sb.append("1".repeat(oneCount / 2))

    bw.write(sb.toString())

    bw.flush()
    br.close()
    bw.close()
}
