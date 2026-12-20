import java.math.BigInteger

fun main() {
    val (n, k) = readln().split(" ").map { it.toInt() }
    val fn = factory(n)
    val fk = factory(k)
    val fx = factory(n - k)

    println(fn.divide(fk.multiply(fx)).toString())
}

private fun factory(n: Int): BigInteger {
    return if (n <= 1) {
        BigInteger.ONE
    } else {
        BigInteger.valueOf(n.toLong()).multiply(factory(n - 1))
    }
}
