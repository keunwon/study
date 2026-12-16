fun main() {
    val bw = System.out.bufferedWriter()
    val n = readln().toInt()

    val arr = CharArray(n) { ' ' }

    for (i in arr.lastIndex downTo 0) {
        arr[i] = '*'
        bw.write(String(arr))
        bw.newLine()
    }

    bw.flush()
    bw.close()
}