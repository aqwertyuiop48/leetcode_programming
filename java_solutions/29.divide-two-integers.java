/*
 * @lc app=leetcode id=29 lang=java
 *
 * [29] Divide Two Integers
 */

// @lc code=start
class Solution {
    public int divide(int dividend, int divisor) {
        return new long[]{Math.abs((long) dividend), Math.abs((long) divisor), 0} instanceof long[] s && IntStream.iterate(31, i -> i >= 0, i -> i - 1).allMatch(i -> (s[0] >> i) < s[1] || (s[0] -= s[1] << i) >= 0 && (s[2] |= 1L << i) >= 0) ? (int) Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, (dividend < 0) != (divisor < 0) ? -s[2] : s[2])) : 0;
    }
}
// @lc code=end
