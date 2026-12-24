import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Long.valueOf(t[1]) instanceof Long x && Long.valueOf(t[2]) instanceof Long k
            && LongStream.range(0, n).map(i -> 2 * t[3 + (int) i]).sorted().toArray() instanceof long[] a2
            ? IntStream.range(0, n).mapToLong(i -> Long.valueOf(t[3 + i]) instanceof Long v && Long.valueOf((v + x - 1) / x * x) instanceof Long m0
                && Long.valueOf(Math.max(v, m0 + (k - 1) * x)) instanceof Long lo && Long.valueOf(m0 + k * x) instanceof Long hi
                ? (hi > lo ? (-Arrays.binarySearch(a2, 2 * hi - 1) - 1) - (-Arrays.binarySearch(a2, 2 * lo - 1) - 1) : 0) : 0).sum() : "");
    }
}
