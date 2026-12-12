import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k
                && (k == 1 ? LongStream.of(1) : k == -1 ? LongStream.of(1, -1) : LongStream.iterate(1, x -> Math.abs(x) <= 100000000000000L, x -> x * k)).toArray() instanceof long[] pw
                && new HashMap<Long, Integer>() instanceof HashMap<Long, Integer> cnt && cnt.put(0L, 1) == null && new long[2] instanceof long[] s
                && IntStream.range(0, n).allMatch(i -> (s[0] += o[2 + i]) != 0.5 && (s[1] += Arrays.stream(pw).map(p -> cnt.getOrDefault(s[0] - p, 0)).sum()) >= 0 && cnt.merge(s[0], 1, Integer::sum) > 0)
                ? s[1] : "");
    }
}
