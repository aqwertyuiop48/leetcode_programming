/*
 * @lc app=leetcode id=34 lang=java
 *
 * [34] Find First and Last Position of Element in Sorted Array
 */

// @lc code=start
class Solution {
    public int[] searchRange(int[] nums, int target) {
        return ((ToIntFunction<IntPredicate>) pr -> IntStream.iterate(Integer.highestOneBit(nums.length), s -> s > 0, s -> s >> 1).reduce(0, (p, s) -> p + s <= nums.length && pr.test(nums[p + s - 1]) ? p + s : p)) instanceof ToIntFunction<IntPredicate> lb && Integer.valueOf(lb.applyAsInt(x -> x < target)) instanceof Integer lo && Integer.valueOf(lb.applyAsInt(x -> x <= target)) instanceof Integer hi && lo < hi ? new int[]{lo, hi - 1} : new int[]{-1, -1};
    }
}
// @lc code=end
