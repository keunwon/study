import java.util.*

class Solution {
    private lateinit var orders: Array<String>

    fun solution(orders: Array<String>, course: IntArray): Array<String> {
        this.orders = orders
        val countMap = hashMapOf<Int, Int>()
        val res = mutableListOf<String>()

        for (n in course) {
            for (order in orders) {
                dfs(countMap, 0, order, 0, n)
            }

            var maxNum = 0
            val bitSet = BitSet(26)

            for ((mask, num) in countMap) {
                if (num > maxNum) {
                    maxNum = num
                    bitSet.clear()
                    bitSet.set(mask)
                } else if (num == maxNum) {
                    bitSet.set(mask)
                }
            }

            if (maxNum > 1) {
                var mask = bitSet.nextSetBit(0)
                while (mask > 0) {
                    val sb = StringBuilder(26)
                    for (i in 0 until 26) {
                        if (mask and (1 shl i) > 0) {
                            sb.append('A' + i)
                        }
                    }
                    res.add(sb.toString())

                    mask = bitSet.nextSetBit(mask + 1)
                }
            }

            countMap.clear()
        }

        return res.apply { sort() }.toTypedArray()
    }

    private fun dfs(
        countMap: MutableMap<Int, Int>,
        orderMask: Int,
        order: String,
        startIndex: Int,
        ret: Int,
    ) {
        if (ret == 0) {
            countMap[orderMask] = countMap.getOrDefault(orderMask, 0) + 1
            return
        }

        for (i in startIndex until order.length) {
            val idx = order[i] - 'A'
            val nextOrderMask = orderMask or (1 shl idx)
            dfs(countMap, nextOrderMask, order, i + 1, ret - 1)
        }
    }
}