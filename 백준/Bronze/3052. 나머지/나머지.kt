fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val mods = BooleanArray(42)
    var count = 0

    repeat(10) {
        val x = br.readLine().toInt()
        val mod = x % 42

        if (!mods[mod]) {
            mods[mod] = true
            ++count
        }
    }

    bw.write(count.toString())

    bw.flush()
    bw.close()
    br.close()
}