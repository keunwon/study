fun main() {
    val bw = System.out.bufferedWriter()
    val n = readln().toInt()

    for (i in 1..n) {
        bw.write(i.toString())
        bw.newLine()
    }

    bw.flush()
    bw.close()
}