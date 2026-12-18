import java.math.BigInteger

fun main() {
    val n = readln().toLong()
    var factory = BigInteger("1")

    for (i in 1L..n) {
        factory = factory.multiply(BigInteger.valueOf(i))
    }

    val st = factory.toString()
    for (i in st.lastIndex downTo 0) {
        if (st[i] != '0') {
            println(st.lastIndex - i)
            return
        }
    }
    println(0)
}