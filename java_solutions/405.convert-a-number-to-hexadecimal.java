/*
 * @lc app=leetcode id=405 lang=java
 *
 * [405] Convert a Number to Hexadecimal
 */

// @lc code=start
class Solution {
    public String toHex(int num) {
        return num == 0 ? "0" : IntStream.iterate(num, x -> x != 0, x -> x >>> 4).mapToObj(x -> "0123456789abcdef".charAt(x & 15)).collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).reverse().toString();
    }
}
// @lc code=end
