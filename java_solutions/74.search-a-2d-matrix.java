/*
 * @lc app=leetcode id=74 lang=java
 *
 * [74] Search a 2D Matrix
 */

// @lc code=start
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        return Integer.valueOf(matrix[0].length) instanceof Integer w && Integer.valueOf(matrix.length * w) instanceof Integer t && Integer.valueOf(IntStream.iterate(Integer.highestOneBit(t), s -> s > 0, s -> s >> 1).reduce(0, (p, s) -> p + s <= t && matrix[(p + s - 1) / w][(p + s - 1) % w] < target ? p + s : p)) instanceof Integer p && p < t && matrix[p / w][p % w] == target;
    }
}
// @lc code=end
