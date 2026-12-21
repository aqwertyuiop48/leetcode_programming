
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && (Integer) sc.nextInt() instanceof Integer m && sc.next() instanceof String t && (Integer) sc.nextInt() instanceof Integer x
                && (Long) ((1L << 61) - 1) instanceof Long M
                && ((LongBinaryOperator) ((a, b) -> (Long) (a * b) instanceof Long lo && (Long) Math.multiplyHigh(a, b) instanceof Long hi && (Long) ((lo & M) + ((lo >>> 61) | (hi << 3))) instanceof Long r ? (r >= M ? r - M : r) : 0)) instanceof LongBinaryOperator mul
                && (Long) (new Random().nextLong(1000000L, M - 5)) instanceof Long B
                && new long[Math.max(n, m) + 2] instanceof long[] pw && new long[n + 1] instanceof long[] hs && new long[m + 1] instanceof long[] ht
                && (pw[0] = 1) == 1
                && IntStream.range(0, Math.max(n, m) + 1).allMatch(i -> (pw[i + 1] = mul.applyAsLong(pw[i], B)) > 0)
                && IntStream.range(0, n).allMatch(i -> (hs[i + 1] = (mul.applyAsLong(hs[i], B) + s.charAt(i)) % M) >= 0)
                && IntStream.range(0, m).allMatch(i -> (ht[i + 1] = (mul.applyAsLong(ht[i], B) + t.charAt(i)) % M) >= 0)
                && new long[2] instanceof long[] dd && new int[8] instanceof int[] w
                && ((IntPredicate) (len -> (dd[1] = ((dd[0] * pw[len]) & M) + (((dd[0] * pw[len]) >>> 61) | (Math.multiplyHigh(dd[0], pw[len]) << 3))) >= 0
                        && ((hs[w[5] + len] - ht[w[6] + len]) == (dd[1] >= M ? dd[1] - M : dd[1]) || (hs[w[5] + len] - ht[w[6] + len] + M) == (dd[1] >= M ? dd[1] - M : dd[1])))) instanceof IntPredicate eq
                && new int[(x + 1) * (n + 1)] instanceof int[] dp 
                ? (IntStream.range(0, (x + 1) * (n + 1)).anyMatch(idx -> (Integer) (idx / (n + 1)) instanceof Integer k && (Integer) (idx % (n + 1)) instanceof Integer i
                        && (i == 0 || (dp[idx] = Math.max(dp[idx], dp[idx - 1])) >= 0)
                        && (dp[idx] == m || (k < x && i < n && (Integer) dp[idx] instanceof Integer j && j < m
                                && s.charAt(i) == t.charAt(j) && (w[3] = Math.min(n - i, m - j)) > 0 && (w[5] = i) >= 0 && (w[6] = j) >= 0 && (dd[0] = (hs[i] - ht[j] + M) % M) >= 0 && (w[0] = 1) == 1 && (w[1] = 2) == 2
                                && IntStream.range(0, 18).anyMatch(z -> !(w[1] <= w[3] && eq.test(w[1]) && (w[0] = w[1]) > 0 && (w[1] *= 2) > 0))
                                && (w[1] = Math.min(w[3], w[1] - 1)) > 0
                                && IntStream.range(0, 18).anyMatch(z -> !(w[0] < w[1]
                                        && (w[2] = (w[0] + w[1] + 1) / 2) > 0
                                        && (eq.test(w[2]) ? (w[0] = w[2]) > 0 : (w[1] = w[2] - 1) >= 0)))
                                && (w[0] == 0 || (dp[(k + 1) * (n + 1) + i + w[0]] = Math.max(dp[(k + 1) * (n + 1) + i + w[0]], j + w[0])) >= 0) && false))) ? "YES" : "NO") : "");
    }
}
