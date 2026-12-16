import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, n).mapToLong(i -> sc.nextLong()).toArray() instanceof long[] a
                && (Long) 1000000007L instanceof Long P
                && IntStream.range(0, n).map(i -> IntStream.range(0, i + 1).filter(j -> (Long) (long) Math.sqrt((double) a[i] * a[j]) instanceof Long s && (s * s == a[i] * a[j] || (s + 1) * (s + 1) == a[i] * a[j])).findFirst().getAsInt()).toArray() instanceof int[] gid
                && new int[n] instanceof int[] cnt && IntStream.of(gid).allMatch(g -> ++cnt[g] > 0)
                && IntStream.range(0, n).filter(g -> cnt[g] > 0).map(g -> cnt[g]).toArray() instanceof int[] sz
                && new long[n + 2] instanceof long[] f && (f[0] = 1) == 1 && IntStream.rangeClosed(1, n).allMatch(i -> (f[i] = f[i - 1] * i % P) > 0)
                && new long[n + 2] instanceof long[] inf && (inf[n] = BigInteger.valueOf(f[n]).modInverse(BigInteger.valueOf(P)).longValue()) > 0 && IntStream.range(0, n).allMatch(t -> (inf[n - 1 - t] = inf[n - t] * (n - t) % P) > 0)
                && new long[(sz.length + 1) * (n + 2)] instanceof long[] pl && (pl[0] = 1) == 1 && (Integer) (n + 2) instanceof Integer W
                && IntStream.range(0, sz.length).allMatch(gi -> (Integer) sz[gi] instanceof Integer s
                        && IntStream.range(0, W * s).allMatch(x -> x / s + x % s + 1 < W && (pl[(gi + 1) * W + x / s + x % s + 1] = (pl[(gi + 1) * W + x / s + x % s + 1] + pl[gi * W + x / s]
                                * (f[s - 1] * inf[x % s] % P * inf[s - 1 - x % s] % P * f[s] % P * inf[x % s + 1] % P * ((s - x % s - 1) % 2 == 0 ? 1 : P - 1) % P) % P) % P) >= 0 || true))
                ? IntStream.rangeClosed(0, n).mapToLong(b -> pl[sz.length * W + b] * f[b] % P).sum() % P : "");
    }
}
