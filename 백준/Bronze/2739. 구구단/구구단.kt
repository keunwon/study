fun main() {
    val bw = System.out.bufferedWriter()
    val n = readln().toInt()

    for (i in 1..9) {
        val m = n * i
        bw.write("$n * $i = $m\n")
    }

    bw.flush()
    bw.close()
}