import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && new TreeMap<Long, Long>() instanceof TreeMap<Long, Long> mp && new long[]{Long.MIN_VALUE} instanceof long[] bt && mp.put(o[1] - 1, 0L) == null
                && IntStream.range(1, n).filter(idx -> Long.valueOf(o[idx + 1]) instanceof Long a
                        && (IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> !(!mp.isEmpty() && mp.lastKey() >= a && mp.pollLastEntry() instanceof Map.Entry<Long, Long> e && Long.valueOf(e.getKey() % a) instanceof Long xn
                                && mp.merge(xn, e.getValue() + (e.getKey() - xn) * idx, Long::max) != null && (bt[0] = Math.max(bt[0], e.getValue() + idx * a * ((e.getKey() - a + 1) / a))) > Long.MIN_VALUE)) || true)
                        && (bt[0] == Long.MIN_VALUE || (mp.merge(a - 1, bt[0], Long::max) != null && (bt[0] = Long.MIN_VALUE) == Long.MIN_VALUE))).count() >= 0
                ? mp.entrySet().stream().mapToLong(e -> e.getValue() + e.getKey() * n).max().getAsLong() : "");
    }
}
