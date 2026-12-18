fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val s = br.readLine()
    val set = hashSetOf<String>()

    for (len in 1..s.length) {
        for (j in 0..(s.length - len)) {
            val word = s.substring(j, j + len)
            set.add(word)
        }
    }

    bw.write(set.size.toString())

    bw.flush()
    bw.close()
    br.close()
}