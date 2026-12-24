import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && new HashMap<Integer, Integer>() instanceof HashMap<Integer, Integer> mp
                && IntStream.range(0, n).allMatch(i -> new long[]{o[1 + i]} instanceof long[] cur
                        && IntStream.rangeClosed(2, 31622).filter(d -> cur[0] % d == 0).peek(d -> mp.merge(d, 1 << ((int) IntStream.rangeClosed(1, 30).takeWhile(e -> cur[0] % (long) Math.pow(d, e) == 0).count() - 1), (u, v) -> u | v)).allMatch(d -> (cur[0] /= (long) Math.pow(d, IntStream.rangeClosed(1, 30).takeWhile(e -> cur[0] % (long) Math.pow(d, e) == 0).count())) > 0)
                        && (cur[0] < 2 || mp.merge((int) cur[0], 1, (u, v) -> u | v) > 0))
                && new HashMap<Integer, Integer>() instanceof HashMap<Integer, Integer> memo && new java.util.function.IntUnaryOperator[1] instanceof java.util.function.IntUnaryOperator[] f
                && (f[0] = m -> memo.containsKey(m) ? memo.get(m) : (Integer) (Long.numberOfTrailingZeros(~IntStream.rangeClosed(1, 32 - Integer.numberOfLeadingZeros(m)).mapToLong(k -> 1L << f[0].applyAsInt((m & ((1 << (k - 1)) - 1)) | (m >> k))).reduce(0L, (u, v) -> u | v))) instanceof Integer v && memo.put(m, v) == null ? v : -1) != null
                && f[0].applyAsInt(0) == 0
                ? (mp.values().stream().mapToInt(m -> f[0].applyAsInt(m)).reduce(0, (u, v) -> u ^ v) != 0 ? "Mojtaba" : "Arpa") : "");
    }
}
