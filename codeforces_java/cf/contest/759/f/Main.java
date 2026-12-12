import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s && (Integer) s.length() instanceof Integer len
                && (LongBinaryOperator) ((b, e) -> LongStream.iterate(30, i -> i >= 0, i -> i - 1).reduce(1L, (r, i) -> r * r % 1000000007L * ((e >> i & 1) == 1 ? b % 1000000007L : 1) % 1000000007L)) instanceof LongBinaryOperator pw
                && (LongUnaryOperator) (d -> LongStream.iterate(30, i -> i >= 0, i -> i - 1).reduce(1L, (r, i) -> r * r % 1000000006L * ((d >> i & 1) == 1 ? 10 : 1) % 1000000006L)) instanceof LongUnaryOperator tq
                && (ToLongBiFunction<String, Long>) ((str, md) -> str.chars().asLongStream().reduce(0, (acc, ch) -> (acc * 10 + ch - 48) % md)) instanceof ToLongBiFunction<String, Long> num
                && (BiPredicate<long[], long[]>) ((f, x) -> (f[0] = (f[0] * pw.applyAsLong(10, x[1]) + x[0]) % 1000000007L) >= 0 && (f[1] = (f[1] + x[1]) % 1000000006L) >= 0) instanceof BiPredicate<long[], long[]> app
                && (BiFunction<String, String, long[]>) ((l, r) -> new long[]{0, 0} instanceof long[] acc && IntStream.rangeClosed(l.length(), r.length()).allMatch(d ->
                        (Long) (d == l.length() ? num.applyAsLong(l, 1000000007L) : pw.applyAsLong(10, d - 1)) instanceof Long aP
                        && (Long) (d == l.length() ? num.applyAsLong(l, 1000000006L) : tq.applyAsLong(d - 1)) instanceof Long aQ
                        && (Long) (d == r.length() ? num.applyAsLong(r, 1000000007L) : (pw.applyAsLong(10, d) + 1000000006L) % 1000000007L) instanceof Long bP
                        && (Long) (d == r.length() ? num.applyAsLong(r, 1000000006L) : (tq.applyAsLong(d) + 1000000005L) % 1000000006L) instanceof Long bQ
                        && (Long) ((bP - aP + 1 + 1000000007L) % 1000000007L) instanceof Long kP && (Long) ((bQ - aQ + 1 + 1000000006L) % 1000000006L) instanceof Long kQ
                        && (Long) pw.applyAsLong(10, d) instanceof Long q
                        && (Long) (q == 1 ? kP : (pw.applyAsLong(q, kQ) - 1 + 1000000007L) % 1000000007L * pw.applyAsLong(q - 1, 1000000005L) % 1000000007L) instanceof Long S0
                        && (Long) (q == 1 ? kP * ((kP - 1 + 1000000007L) % 1000000007L) % 1000000007L * 500000004L % 1000000007L
                            : (Long) pw.applyAsLong(q, kQ) instanceof Long qk ? ((q - kP * qk % 1000000007L + (kP - 1 + 1000000007L) % 1000000007L * qk % 1000000007L * q % 1000000007L) % 1000000007L + 1000000007L) % 1000000007L
                                * pw.applyAsLong((1 - q + 1000000007L) % 1000000007L * ((1 - q + 1000000007L) % 1000000007L) % 1000000007L, 1000000005L) % 1000000007L : 0L) instanceof Long S1
                        && app.test(acc, new long[]{((bP * S0 - S1) % 1000000007L + 1000000007L) % 1000000007L, kQ * d % 1000000006L})) ? acc : null) instanceof BiFunction<String, String, long[]> rg
                && (IntUnaryOperator) (p -> IntStream.range(p, len).filter(i -> !Character.isDigit(s.charAt(i))).findFirst().orElse(len)) instanceof IntUnaryOperator end
                && new ArrayDeque<long[]>() instanceof ArrayDeque<long[]> stk && stk.offerFirst(new long[]{0, 0, 1, 1}) && new int[1] instanceof int[] pos
                && Stream.generate(() -> 0).takeWhile(z -> pos[0] < len).allMatch(z -> s.charAt(pos[0]) == '+' ? ++pos[0] > 0
                        : s.charAt(pos[0]) == ')' ? stk.pop() instanceof long[] f && (Long) pw.applyAsLong(10, f[1]) instanceof Long q
                            && app.test(stk.peek(), new long[]{q == 1 ? f[0] * f[2] % 1000000007L : f[0] * ((pw.applyAsLong(q, f[3]) - 1 + 1000000007L) % 1000000007L) % 1000000007L * pw.applyAsLong(q - 1, 1000000005L) % 1000000007L, f[1] * f[3] % 1000000006L}) && ++pos[0] > 0
                        : (Integer) end.applyAsInt(pos[0]) instanceof Integer j && s.substring(pos[0], j) instanceof String N
                            && (j < len && s.charAt(j) == '-' ? (Integer) end.applyAsInt(j + 1) instanceof Integer k && app.test(stk.peek(), rg.apply(N, s.substring(j + 1, k))) && (pos[0] = k) > 0
                                : j < len && s.charAt(j) == '(' ? stk.offerFirst(new long[]{0, 0, num.applyAsLong(N, 1000000007L), num.applyAsLong(N, 1000000006L)}) && (pos[0] = j + 1) > 0
                                : app.test(stk.peek(), new long[]{num.applyAsLong(N, 1000000007L), N.length() % 1000000006L}) && (pos[0] = j) > 0))
                ? stk.peek()[0] : "");
    }
}
