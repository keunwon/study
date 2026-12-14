import java.util.StringTokenizer

fun main() {
    val br = System.`in`.bufferedReader()
    val bw = System.out.bufferedWriter()

    var st = StringTokenizer(br.readLine())
    val p = st.nextToken().toInt()
    val m = st.nextToken().toInt()
    val rooms = arrayOfNulls<Room>(p)
    var roomLimit = 0

    repeat(p) {
        st = StringTokenizer(br.readLine())
        val level = st.nextToken().toInt()
        val nickname = st.nextToken()

        for (i in 0 until roomLimit) {
            val room = rooms[i]!!
            if (room.enter(level, nickname)) {
                return@repeat
            }
        }

        rooms[roomLimit++] = Room(level, m).apply { enter(level, nickname) }
    }

    val startMessage = "Started!\n"
    val waitMessage = "Waiting!\n"

    for (i in 0 until roomLimit) {
        val room = rooms[i]!!

        bw.write(
            if (room.isFull()) {
                startMessage
            } else {
                waitMessage
            }
        )

        bw.write(room.sortUsersToString())
    }

    bw.flush()
    br.close()
    bw.close()
}

private class Room(
    level: Int,
    val personnel: Int,
) {
    private val users = ArrayList<User>(personnel)
    private val levelRange = IntRange(level - 10, level + 10)

    fun enter(level: Int, nickname: String): Boolean {
        if (level in levelRange && personnel > users.size) {
            users.add(User(level, nickname))
            return true
        }
        return false
    }

    fun isFull(): Boolean = users.size == personnel

    fun sortUsersToString(): String {
        users.sortBy { it.nickname }

        val sb = StringBuilder()
        for ((level, nickname) in users) {
            sb.append("$level $nickname\n")
        }
        return sb.toString()
    }

    data class User(val level: Int, val nickname: String)
}
