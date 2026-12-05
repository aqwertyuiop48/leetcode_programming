/*
 * @lc app=leetcode id=24 lang=java
 *
 * [24] Swap Nodes in Pairs
 */

// @lc code=start
class Solution {
    public ListNode swapPairs(ListNode head) {
        return Stream.iterate(head, Objects::nonNull, x -> x.next).toArray(ListNode[]::new) instanceof ListNode[] a && IntStream.range(0, a.length).map(i -> (i ^ 1) < a.length ? i ^ 1 : i).toArray() instanceof int[] o && IntStream.range(0, a.length).allMatch(k -> (a[o[k]].next = k + 1 < a.length ? a[o[k + 1]] : null) == null || true) && a.length > 0 ? a[o[0]] : null;
    }
}
// @lc code=end
