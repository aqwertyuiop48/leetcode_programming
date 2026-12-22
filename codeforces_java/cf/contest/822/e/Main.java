import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && (Integer) sc.nextInt() instanceof Integer m && sc.next() instanceof String t && (Integer) sc.nextInt() instanceof Integer x
                && (Long) (1000003L + (System.nanoTime() & 1048575L) * 7919L) instanceof Long B
                && new long[Math.max(n, m) + 1] instanceof long[] P && (P[0] = 1) == 1
                && (LongBinaryOperator) ((a, b) -> ((a * b) & 2305843009213693951L) + (((a * b) >>> 61) | (Math.multiplyHigh(a, b) << 3))) instanceof LongBinaryOperator mm
                && (LongUnaryOperator) (r -> ((r & 2305843009213693951L) + (r >>> 61)) >= 2305843009213693951L ? ((r & 2305843009213693951L) + (r >>> 61)) - 2305843009213693951L : ((r & 2305843009213693951L) + (r >>> 61))) instanceof LongUnaryOperator fin
                && IntStream.range(0, Math.max(n, m)).allMatch(i -> (P[i + 1] = fin.applyAsLong(mm.applyAsLong(P[i], B))) > 0)
                && new long[n + 1] instanceof long[] HS && new long[m + 1] instanceof long[] HT
                && IntStream.range(0, n).allMatch(i -> (HS[i + 1] = fin.applyAsLong(mm.applyAsLong(HS[i], B) + s.charAt(i))) > 0)
                && IntStream.range(0, m).allMatch(i -> (HT[i + 1] = fin.applyAsLong(mm.applyAsLong(HT[i], B) + t.charAt(i))) > 0)
                && new int[n] instanceof int[] cs && IntStream.range(0, n).allMatch(i -> (cs[i] = s.charAt(i)) > 0)
                && new int[m] instanceof int[] ct && IntStream.range(0, m).allMatch(i -> (ct[i] = t.charAt(i)) > 0)
                && (LongBinaryOperator) ((r, e) -> ((r & 2305843009213693951L) + (r >>> 61)) - (e < 0 ? e + 2305843009213693951L : e)) instanceof LongBinaryOperator dif
                && (LongPredicate) (d -> d == 0 || d == 2305843009213693951L) instanceof LongPredicate nz
                && new int[7] instanceof int[] w && new long[1] instanceof long[] dd
                && (IntPredicate) (c -> nz.test(dif.applyAsLong(mm.applyAsLong(dd[0], P[c]), HS[w[1] + c] - HT[w[2] + c]))) instanceof IntPredicate eqp
                && (LongUnaryOperator) (st -> st < 0 || (int) st >= ((int) ((st >>> 32) & 2147483647L)) ? st : eqp.test(Math.min(2 * (int) st, ((int) ((st >>> 32) & 2147483647L)))) ? (st & -4294967296L) | Math.min(2 * (int) st, ((int) ((st >>> 32) & 2147483647L))) : Long.MIN_VALUE | ((long) (Math.min(2 * (int) st, ((int) ((st >>> 32) & 2147483647L))) - 1) << 32) | (st & 4294967295L)) instanceof LongUnaryOperator gs
                && (LongUnaryOperator) (st -> (int) st >= ((int) ((st >>> 32) & 2147483647L)) ? st : eqp.test((((int) st + ((int) ((st >>> 32) & 2147483647L)) + 1) >> 1)) ? (st & -4294967296L) | (((int) st + ((int) ((st >>> 32) & 2147483647L)) + 1) >> 1) : (st & 4294967295L) | ((long) ((((int) st + ((int) ((st >>> 32) & 2147483647L)) + 1) >> 1) - 1) << 32)) instanceof LongUnaryOperator bs
                && (LongUnaryOperator) (z -> bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(bs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(gs.applyAsLong(z))))))))))))))))))))))))))))))))) instanceof LongUnaryOperator lc
                && (IntPredicate) (z -> (w[3] = Math.min(n - w[1], m - w[2])) > 0
                        && (w[0] = (w[3] >= 2 && cs[w[1] + 1] == ct[w[2] + 1]) ? ((((dd[0] = HS[w[1]] >= HT[w[2]] ? HS[w[1]] - HT[w[2]] : HS[w[1]] - HT[w[2]] + 2305843009213693951L) >= 0) && eqp.test(w[3])) ? w[3] : (int) lc.applyAsLong(2L | ((long) (w[3] - 1) << 32))) : 1) > 0) instanceof IntPredicate lcpf
                && new int[(x + 1) * (n + 1)] instanceof int[] dp
                ? (IntStream.range(0, ((x + 1) * (n + 1) + 65535) / 65536).anyMatch(ch -> IntStream.range(ch * 65536, Math.min((x + 1) * (n + 1), ch * 65536 + 65536)).filter(idx -> (w[6] = idx / (n + 1)) >= 0 && (w[1] = idx - w[6] * (n + 1)) >= 0
                        && (w[1] == 0 || (dp[idx] = Math.max(dp[idx], dp[idx - 1])) >= 0)
                        && (dp[idx] == m || (w[6] < x && w[1] < n && (w[2] = dp[idx]) < m && cs[w[1]] == ct[w[2]] && lcpf.test(0)
                                && (dp[(w[6] + 1) * (n + 1) + w[1] + w[0]] = Math.max(dp[(w[6] + 1) * (n + 1) + w[1] + w[0]], w[2] + w[0])) < 0))).count() > 0) ? "YES" : "NO") : "");
    }
}
