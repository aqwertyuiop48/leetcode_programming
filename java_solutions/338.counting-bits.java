/*
 * @lc app=leetcode id=338 lang=java
 *
 * [338] Counting Bits
 */

// @lc code=start
class Solution {
    public int[] countBits(int n) {
        return new int[n + 1] instanceof int[] a && IntStream.rangeClosed(1, n).allMatch(i -> (a[i] = a[i >> 1] + (i & 1)) >= 0) ? a : new int[0];
    }
}
// @lc code=end
