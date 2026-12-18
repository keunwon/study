fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val (n, m) = br.readLine().split(" ").map { it.toInt() }
    val idMap = HashMap<Int, String>(n * 2)
    val nameMap = HashMap<String, Int>(n * 2)

    for (id in 1..n) {
        val name = br.readLine()
        idMap[id] = name
        nameMap[name] = id
    }

    repeat(m) {
        val input = br.readLine()
        bw.write(
            if (input[0].isDigit()) {
                idMap.getValue(input.toInt())
            } else {
                nameMap.getValue(input).toString()
            }
        )
        bw.newLine()
    }

    bw.flush()
    bw.close()
    br.close()
}