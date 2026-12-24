import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Integer.valueOf((int) t[1]) instanceof Integer m && Long.valueOf(t[3]) instanceof Long vmax
            && new long[]{t[2]} instanceof long[] seed && new long[2] instanceof long[] sx
            && new java.util.function.LongSupplier[1] instanceof java.util.function.LongSupplier[] rnd
            && (rnd[0] = () -> (sx[0] = seed[0]) >= 0 && (seed[0] = (seed[0] * 7 + 13) % 1000000007L) >= 0 ? sx[0] : 0) != null
            && new TreeMap<Integer, Long>() instanceof TreeMap<Integer, Long> tm
            && IntStream.rangeClosed(1, n).filter(i -> tm.put(i, rnd[0].getAsLong() % vmax + 1) != null).count() >= 0
            && tm.put(n + 1, 0L) == null && new long[1] instanceof long[] ym && new java.util.function.LongBinaryOperator[1] instanceof java.util.function.LongBinaryOperator[] pw
            && (pw[0] = (bb, e) -> e == 0 ? 1 % ym[0] : (e & 1) == 1 ? bb * pw[0].applyAsLong(bb * bb % ym[0], e >> 1) % ym[0] : pw[0].applyAsLong(bb * bb % ym[0], e >> 1)) != null && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, m).filter(z -> Long.valueOf(rnd[0].getAsLong() % 4 + 1) instanceof Long op
                && Integer.valueOf((int) (rnd[0].getAsLong() % n + 1)) instanceof Integer l0 && Integer.valueOf((int) (rnd[0].getAsLong() % n + 1)) instanceof Integer r0
                && Integer.valueOf(Math.min(l0, r0)) instanceof Integer l && Integer.valueOf(Math.max(l0, r0)) instanceof Integer r
                && Long.valueOf(op == 3 ? rnd[0].getAsLong() % (r - l + 1) + 1 : rnd[0].getAsLong() % vmax + 1) instanceof Long x
                && Long.valueOf(op == 4 ? rnd[0].getAsLong() % vmax + 1 : 1) instanceof Long y
                && (ym[0] = y) >= 0 && (tm.containsKey(l) || tm.put(l, tm.floorEntry(l).getValue()) != null || true)
                && (tm.containsKey(r + 1) || tm.put(r + 1, tm.floorEntry(r + 1).getValue()) != null || true)
                && (op == 1 ? tm.subMap(l, true, r, true).entrySet().stream().mapToLong(en -> en.setValue(en.getValue() + x)).sum() >= 0
                    : op == 2 ? tm.subMap(l, true, r, true).keySet().removeIf(k -> true) && tm.put(l, x) == null || true
                    : tm.subMap(l, true, r, true).keySet().stream().mapToInt(Integer::intValue).toArray() instanceof int[] ks
                        && tm.subMap(l, true, r, true).values().stream().mapToLong(Long::longValue).toArray() instanceof long[] vs
                        && (op == 3
                            ? IntStream.range(0, ks.length).mapToLong(j -> vs[j] << 17 | j).sorted().mapToInt(kk -> (int) (kk & 131071)).toArray() instanceof int[] ord
                                && (sx[1] = 0) == 0
                                && sb.append(vs[ord[IntStream.range(0, ks.length).filter(j -> (sx[1] += (ord[j] + 1 < ks.length ? ks[ord[j] + 1] : r + 1) - ks[ord[j]]) >= x).findFirst().getAsInt()]]).append('\n').length() > 0
                            : sb.append(IntStream.range(0, ks.length).mapToLong(j -> ((j + 1 < ks.length ? ks[j + 1] : r + 1) - ks[j]) * pw[0].applyAsLong(vs[j] % y, x) % y).sum() % y).append('\n').length() > 0))
                && false).count() >= 0
            ? sb : "");
    }
}
