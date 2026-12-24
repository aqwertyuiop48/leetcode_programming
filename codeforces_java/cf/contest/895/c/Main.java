import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && new boolean[71] instanceof boolean[] present
            && IntStream.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67).toArray() instanceof int[] pr
            && IntStream.range(0, n).filter(i -> (present[(int) t[1 + i]] = true) == false).count() >= 0
            && new int[19] instanceof int[] bs && new int[2] instanceof int[] rk && new int[1] instanceof int[] xs
            && IntStream.rangeClosed(1, 70).filter(v -> present[v]
                && (xs[0] = IntStream.range(0, 19).map(j -> ((int) IntStream.rangeClosed(1, 6).filter(e -> v % (long) Math.pow(pr[j], e) == 0).count() % 2) << j).sum()) >= 0
                && IntStream.range(0, 19).anyMatch(z -> Integer.valueOf(18 - z) instanceof Integer b && (xs[0] >> b & 1) == 1
                    && (bs[b] == 0 ? (bs[b] = xs[0]) + (rk[0]++) >= 0 : (xs[0] ^= bs[b]) < 0))).count() >= 0
            ? java.math.BigInteger.TWO.modPow(java.math.BigInteger.valueOf(n - rk[0]), java.math.BigInteger.valueOf(1000000007L)).subtract(java.math.BigInteger.ONE).mod(java.math.BigInteger.valueOf(1000000007L)) : "");
    }
}
