fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    loop@ while (true) {
        val s = br.readLine()
        if (s == "0") {
            break
        }

        var l = 0
        var r = s.lastIndex

        while (l < r) {
            if (s[l] != s[r]) {
                bw.write("no\n")
                continue@loop
            }
            ++l
            --r
        }

        bw.write("yes\n")
    }

    bw.flush()
    bw.close()
    br.close()
}