fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val s = br.readLine()
    bw.write(
        when (s) {
            "1 2 3 4 5 6 7 8" -> "ascending"
            "8 7 6 5 4 3 2 1" -> "descending"
            else -> "mixed"
        }
    )

    bw.flush()
    bw.close()
    br.close()
}