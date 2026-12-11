class Solution {
    private lateinit var graph: Array<MutableList<Node>>
    private var infection = -1

    private var res = 0

    fun solution(n: Int, infection: Int, edges: Array<IntArray>, k: Int): Int {
        this.graph = Array(n + 1) { mutableListOf() }
        this.infection = infection

        for ((i, j, type) in edges) {
            graph[i].add(Node(j, type))
            graph[j].add(Node(i, type))
        }

        combination(IntArray(k), 0)

        return res
    }

    private fun combination(pick: IntArray, depth: Int) {
        if (depth == pick.size) {
            val x = simulation(pick)
            res = maxOf(res, x)
            return
        }

        for (i in 1..3) {
            if (depth > 0 && i == pick[depth - 1]) {
                continue
            }

            pick[depth] = i
            combination(pick, depth + 1)
        }
    }

    private fun simulation(pick: IntArray): Int {
        val n = graph.size
        val types = ArrayList<Int>(n).apply { add(infection) }

        for (p in pick) {
            val q = ArrayDeque<Int>(n)
            val visited = BooleanArray(n + 1)

            for (type in types) {
                q.addLast(type)
                visited[type] = true
            }

            while (q.isNotEmpty()) {
                val cur = q.removeFirst()

                for (adj in graph[cur]) {
                    if (!visited[adj.id] && adj.type == p) {
                        visited[adj.id] = true
                        q.addLast(adj.id)
                        types.add(adj.id)
                    }
                }
            }
        }

        return types.size
    }

    private class Node(val id: Int, val type: Int)
}