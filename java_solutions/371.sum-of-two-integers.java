/*
 * @lc app=leetcode id=371 lang=java
 *
 * [371] Sum of Two Integers
 */

// @lc code=start
class Solution {
    public int getSum(int a, int b) {
        return Stream.iterate(new int[]{a, b}, p -> new int[]{p[0] ^ p[1], (p[0] & p[1]) << 1}).filter(p -> p[1] == 0).findFirst().get()[0];
    }
}
// @lc code=end
