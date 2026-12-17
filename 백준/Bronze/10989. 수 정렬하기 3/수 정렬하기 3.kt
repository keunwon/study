fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val numbers = IntArray(n) { br.readLine().toInt() }

    numbers.sort()

    for (num in numbers) {
        bw.write("${num.toString()}\n")
    }

    bw.flush()
    bw.close()
    br.close()
}