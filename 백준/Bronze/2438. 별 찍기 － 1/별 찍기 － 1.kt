fun main() {
    val bw = System.out.bufferedWriter()

    val n = readln().toInt()
    val sb = StringBuilder(n)

    repeat(n) {
        sb.append('*')
        bw.write(sb.toString())
        bw.newLine()
    }

    bw.flush()
    bw.close()
}