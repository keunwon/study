import java.util.StringTokenizer

fun main() {
    val st = StringTokenizer(readln())
    var h = st.nextToken().toInt()
    var m = st.nextToken().toInt()

    m -= 45
    if (m < 0) {
        m += 60
        --h
    }

    if (h < 0) {
        h += 24
    }

    println("$h $m")
}