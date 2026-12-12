import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer q
                && new long[18][18] instanceof long[][] P && IntStream.range(0, 18 * 18).allMatch(z -> (P[z / 18][z % 18] = z % 18 == 0 ? 1 : P[z / 18][z % 18 - 1] * (z / 18)) != 0.5)
                && (ToLongFunction<String>) (N -> (Integer) N.length() instanceof Integer L && N.chars().map(ch -> Character.digit(ch, 16)).toArray() instanceof int[] dg
                        ? IntStream.range(0, 16).filter(d -> d / 4 <= L - 1).mapToLong(d -> (Integer) (d / 4) instanceof Integer p && (Integer) (d % 4) instanceof Integer b
                            && (LongBinaryOperator) ((D, r) -> D < 0 ? (r == 0 ? 1 : 0) : p < r ? ((((D + 1) >> (b + 1)) << b) + Math.max(0, (D + 1) % (2L << b) - (1L << b))) * P[(int) D + 1][(int) r - 1] : P[(int) D + 1][(int) r]) instanceof LongBinaryOperator A
                            && new long[]{0, 0, 1} instanceof long[] s
                            ? IntStream.range(0, L).allMatch(i -> (Integer) (L - 1 - i) instanceof Integer pos && (s[0] += IntStream.range(0, Math.min(dg[i], d + 1)).filter(c -> pos - p != 0 || (c >> b & 1) == 1)
                                    .mapToLong(c -> s[1] == 1 || c == d ? A.applyAsLong(d, pos) : A.applyAsLong(d, pos) - A.applyAsLong(d - 1, pos)).sum()) >= 0
                                && dg[i] <= d && (pos - p != 0 || (dg[i] >> b & 1) == 1) && (s[1] |= dg[i] == d ? 1 : 0) >= 0) && s[1] == 1 ? s[0] + 1 : s[0] : 0).sum() : 0) instanceof ToLongFunction<String> cnt
                ? IntStream.range(0, q).mapToObj(i -> sc.next() instanceof String l && sc.next() instanceof String r ? String.valueOf(cnt.applyAsLong(r) - cnt.applyAsLong(Long.toHexString(Math.max(0, Long.parseLong(l, 16) - 1)))) : "").collect(Collectors.joining("\n")) : "");
    }
}
