fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    val vowels = charArrayOf('a', 'e', 'i', 'o', 'u')
    while (true) {
        val input = br.readLine()
        if (input == "end") {
            break
        }

        var vowelCount = 0
        var consonantCount = 0
        var hasVowel = false
        var valid = true

        if (input[0] in vowels) {
            ++vowelCount
            hasVowel = true
        } else {
            ++consonantCount
        }

        for (i in 1 until input.length) {
            val c = input[i]

            if (c != 'o' && c != 'e' && c == input[i - 1]) {
                valid = false
                break
            }

            if (c in vowels) {
                if (!hasVowel) {
                    hasVowel = true
                }

                if (consonantCount > 0) {
                    consonantCount = 0
                    vowelCount = 1
                } else {
                    ++vowelCount
                }
            } else {
                if (vowelCount > 0) {
                    vowelCount = 0
                    consonantCount = 1
                } else {
                    ++consonantCount
                }
            }

            if (vowelCount == 3 || consonantCount == 3) {
                valid = false
                break
            }
        }

        val message = if (hasVowel && valid) {
            "acceptable."
        } else {
            "not acceptable."
        }
        bw.write(
            "<$input> is $message\n"
        )
    }

    bw.flush()
    br.close()
    bw.close()
}
