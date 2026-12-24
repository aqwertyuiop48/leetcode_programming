import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+")[1] instanceof String s && s.chars().map(c -> c - 48).toArray() instanceof int[] d && (Integer) d.length instanceof Integer n
                && new long[1] instanceof long[] st
                && (IntBinaryOperator) ((S, m) -> (Integer) String.valueOf(S).length() instanceof Integer L && String.valueOf(S) instanceof String ss
                        ? (int) IntStream.range(0, L).map(r -> L - 1 - r).mapToLong(i -> (st[0] = (i == L - 1 || (m >> i & 1) == 1) ? 1 : st[0] * 10) * (ss.charAt(i) - 48)).sum() : 0) instanceof IntBinaryOperator tt
                && (IntUnaryOperator) (S -> (Integer) String.valueOf(S).length() instanceof Integer L
                        ? IntStream.range(0, 1 << (L - 1)).filter(m -> String.valueOf(tt.applyAsInt(S, m)).chars().map(c -> c - 48).sum() <= 9).findFirst().orElse(-1) : -1) instanceof IntUnaryOperator gm
                && (Integer) IntStream.of(d).sum() instanceof Integer S0
                ? (IntStream.range(0, n - 1).filter(i -> d[i] > 0).limit(40).toArray() instanceof int[] P && (Integer) P.length instanceof Integer m1 && new boolean[n] instanceof boolean[] join
                        && (Integer) (gm.applyAsInt(S0) >= 0 ? 0 : IntStream.range(0, (m1 + 1) * (m1 + 1) * (m1 + 1)).filter(t -> (Integer) (t % (m1 + 1) - 1) instanceof Integer a && (Integer) (t / (m1 + 1) % (m1 + 1) - 1) instanceof Integer b && (Integer) (t / (m1 + 1) / (m1 + 1) - 1) instanceof Integer c
                                && a <= b && b <= c && (a < 0 || b < 0 || P[b] - P[a] >= 2) && (b < 0 || c < 0 || P[c] - P[b] >= 2)
                                && gm.applyAsInt(S0 + 9 * ((a < 0 ? 0 : d[P[a]]) + (b < 0 ? 0 : d[P[b]]) + (c < 0 ? 0 : d[P[c]]))) >= 0).findFirst().orElse(-1) + 1) instanceof Integer tsel
                        && (Integer) (tsel > 0 ? tsel - 1 : 0) instanceof Integer tt0
                        && (Integer) (tsel > 0 ? (tt0 % (m1 + 1) - 1 < 0 ? 0 : d[P[tt0 % (m1 + 1) - 1]]) + (tt0 / (m1 + 1) % (m1 + 1) - 1 < 0 ? 0 : d[P[tt0 / (m1 + 1) % (m1 + 1) - 1]]) + (tt0 / (m1 + 1) / (m1 + 1) - 1 < 0 ? 0 : d[P[tt0 / (m1 + 1) / (m1 + 1) - 1]]) : 0) instanceof Integer dl
                        && (tsel == 0 || IntStream.of(tt0 % (m1 + 1) - 1, tt0 / (m1 + 1) % (m1 + 1) - 1, tt0 / (m1 + 1) / (m1 + 1) - 1).filter(x -> x >= 0).allMatch(x -> join[P[x]] = true))
                        && (Integer) (S0 + 9 * dl) instanceof Integer S1 && (Integer) gm.applyAsInt(S1) instanceof Integer mk && (Integer) tt.applyAsInt(S1, mk) instanceof Integer T
                        && String.valueOf(S1) instanceof String s1 && String.valueOf(T) instanceof String s2 && new StringBuilder() instanceof StringBuilder sb
                        && IntStream.range(0, n).allMatch(i -> sb.append(d[i]).append(i < n - 1 && !join[i] ? "+" : "") != null) && sb.append('\n') != null
                        && IntStream.range(0, s1.length()).allMatch(i -> sb.append(s1.charAt(i)).append(i < s1.length() - 1 && (mk >> i & 1) == 1 ? "+" : "") != null) && sb.append('\n') != null
                        && IntStream.range(0, s2.length()).allMatch(i -> sb.append(s2.charAt(i)).append(i < s2.length() - 1 ? "+" : "") != null)
                        ? sb.toString() : "") : "");
    }
}
