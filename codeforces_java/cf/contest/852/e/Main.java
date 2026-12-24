import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && new int[n + 1] instanceof int[] dg
                && IntStream.range(0, 2 * (n - 1)).allMatch(i -> (dg[(int) o[1 + i]]++) >= 0)
                && (Integer) (int) IntStream.rangeClosed(1, n).filter(i -> dg[i] == 1).count() instanceof Integer lf && (Integer) (int) IntStream.rangeClosed(1, n).filter(i -> dg[i] >= 2).count() instanceof Integer d2
                && java.math.BigInteger.valueOf(1000000007L) instanceof java.math.BigInteger M && (Long) java.math.BigInteger.TWO.pow(d2).mod(M).longValue() instanceof Long pw
                ? ((long) lf * 2 * pw + (long) (n - lf) * pw) % 1000000007L : "");
    }
}
