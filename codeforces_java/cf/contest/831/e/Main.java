
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(w[i + 1])).toArray() instanceof int[] a
                && IntStream.range(0, n).mapToLong(i -> ((long) a[i] << 17) | (i + 1)).sorted().toArray() instanceof long[] k
                && IntStream.range(0, n + 1).map(i -> i & -i).toArray() instanceof int[] t
                && ((IntUnaryOperator) x -> IntStream.iterate(x, j -> j > 0, j -> j & (j - 1)).map(j -> t[j]).sum()) instanceof IntUnaryOperator pre
                && new int[2] instanceof int[] st && new long[1] instanceof long[] ans
                && IntStream.range(0, n).allMatch(i -> (i + 1 < n && (k[i] >> 17) == (k[i + 1] >> 17))
                        || ((Integer) (int) (k[st[1]] & 131071) instanceof Integer p1 && (Integer) (int) (k[i] & 131071) instanceof Integer pm && (Integer) st[0] instanceof Integer c
                        && (Integer) (p1 > c ? pm : (int) (k[st[1] + (int) IntStream.range(st[1], i + 1).filter(j -> (k[j] & 131071) < c).count() - 1] & 131071)) instanceof Integer nc
                        && (ans[0] += (p1 > c ? pre.applyAsInt(pm) - pre.applyAsInt(c) : pre.applyAsInt(n) - pre.applyAsInt(c) + pre.applyAsInt(nc))) >= 0
                        && IntStream.rangeClosed(st[1], i).mapToLong(j -> IntStream.iterate((int) (k[j] & 131071), q -> q <= n, q -> q + (q & -q)).map(q -> t[q]--).sum()).sum() >= 0
                        && (st[0] = nc) >= 0 && (st[1] = i + 1) > 0))
                ? ans[0] : "");
    }
}
