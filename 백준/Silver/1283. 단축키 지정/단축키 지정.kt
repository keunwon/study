fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val n = br.readLine().toInt()
    val alphabet = BooleanArray(26)

    repeat(n) {
        val tokens = br.readLine().split(" ")

        for (i in tokens.indices) {
            val c = tokens[i][0].uppercaseChar() - 'A'
            if (alphabet[c]) {
                continue
            }

            alphabet[c] = true

            for (j in 0 until i) {
                bw.write(tokens[j])
                bw.write(" ")
            }

            bw.write("[${tokens[i][0]}]${tokens[i].substring(1)}")

            for (j in i + 1 until tokens.size) {
                bw.write(" ")
                bw.write(tokens[j])
            }

            bw.newLine()
            return@repeat
        }

        for (i in tokens.indices) {
            val token = tokens[i]

            for (j in 1 until token.length) {
                val c = token[j].uppercaseChar() - 'A'
                if (alphabet[c]) {
                    continue
                }

                alphabet[c] = true

                for (k in 0 until i) {
                    bw.write(tokens[k])
                    bw.write(" ")
                }

                bw.write("${token.substring(0, j)}[${token[j]}]${token.substring(j + 1)}")

                for (k in i + 1 until tokens.size) {
                    bw.write(" ")
                    bw.write(tokens[k])
                }

                bw.newLine()
                return@repeat
            }
        }

        for (token in tokens) {
            bw.write(token)
            bw.write(" ")
        }
        bw.newLine()
    }

    bw.flush()
    br.close()
    bw.close()
}
