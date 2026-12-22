import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && (Integer) sc.nextInt() instanceof Integer m && sc.next() instanceof String t && (Integer) sc.nextInt() instanceof Integer x
                && (Long) 2305843009213693951L instanceof Long M
                && (Long) (1000003L + (System.nanoTime() & 1048575L) * 7919L) instanceof Long B
                && new long[Math.max(n, m) + 1] instanceof long[] P && (P[0] = 1) == 1
                && (LongBinaryOperator) ((a, b) -> ((a * b) & M) + (((a * b) >>> 61) | (Math.multiplyHigh(a, b) << 3))) instanceof LongBinaryOperator m1
                && (LongUnaryOperator) (r -> ((r & M) + (r >>> 61)) >= M ? ((r & M) + (r >>> 61)) - M : ((r & M) + (r >>> 61))) instanceof LongUnaryOperator fin
                && (LongBinaryOperator) ((a, b) -> fin.applyAsLong(m1.applyAsLong(a, b))) instanceof LongBinaryOperator mm
                && IntStream.range(0, Math.max(n, m)).allMatch(i -> (P[i + 1] = mm.applyAsLong(P[i], B)) > 0)
                && new long[n + 1] instanceof long[] GS && new long[m + 1] instanceof long[] GT
                && IntStream.range(0, n).allMatch(i -> (GS[i + 1] = fin.applyAsLong(GS[i] + mm.applyAsLong(s.charAt(i), P[i]))) >= 0)
                && IntStream.range(0, m).allMatch(i -> (GT[i + 1] = fin.applyAsLong(GT[i] + mm.applyAsLong(t.charAt(i), P[i]))) >= 0)
                && new int[n] instanceof int[] cs && IntStream.range(0, n).allMatch(i -> (cs[i] = s.charAt(i)) > 0)
                && new int[m] instanceof int[] ct && IntStream.range(0, m).allMatch(i -> (ct[i] = t.charAt(i)) > 0)
                && (LongBinaryOperator) ((p, q) -> p >= q ? p - q : p - q + M) instanceof LongBinaryOperator sb
                && new int[4] instanceof int[] w
                && (IntPredicate) (bit -> w[0] + bit > w[3]
                        || mm.applyAsLong(sb.applyAsLong(GS[w[1] + w[0] + bit], GS[w[1]]), P[w[2]]) != mm.applyAsLong(sb.applyAsLong(GT[w[2] + w[0] + bit], GT[w[2]]), P[w[1]])
                        || (w[0] += bit) >= 0) instanceof IntPredicate st
                && new int[(x + 1) * (n + 1)] instanceof int[] dp
                ? (IntStream.range(0, (x + 1) * (n + 1)).anyMatch(idx -> (Integer) (idx / (n + 1)) instanceof Integer k && (Integer) (idx % (n + 1)) instanceof Integer i
                        && (i == 0 || (dp[idx] = Math.max(dp[idx], dp[idx - 1])) >= 0)
                        && (dp[idx] == m || (k < x && i < n && (Integer) dp[idx] instanceof Integer j && j < m
                                && cs[i] == ct[j]
                                && (w[0] = 0) == 0 && (w[1] = i) >= 0 && (w[2] = j) >= 0 && (w[3] = Math.min(n - i, m - j)) > 0
                                && (st.test(65536) & st.test(32768) & st.test(16384) & st.test(8192) & st.test(4096) & st.test(2048) & st.test(1024) & st.test(512) & st.test(256) & st.test(128) & st.test(64) & st.test(32) & st.test(16) & st.test(8) & st.test(4) & st.test(2) & st.test(1))
                                && (dp[(k + 1) * (n + 1) + i + w[0]] = Math.max(dp[(k + 1) * (n + 1) + i + w[0]], j + w[0])) < 0))) ? "YES" : "NO") : "");
    }
}
