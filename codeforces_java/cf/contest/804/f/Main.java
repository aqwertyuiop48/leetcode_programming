import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && (Long) 1000000007L instanceof Long M && new int[16100] instanceof int[] ts && new int[4] instanceof int[] cn
                && IntStream.range(0, raw.length).filter(i -> raw[i] > 32 && (i == 0 || raw[i - 1] <= 32)).allMatch(i -> (ts[cn[0]++] = i) >= 0)
                && ((IntUnaryOperator) (k -> IntStream.range(ts[k], raw.length).takeWhile(i -> raw[i] > 32).reduce(0, (u, i) -> u * 10 + raw[i] - 48))) instanceof IntUnaryOperator pint
                && (Integer) pint.applyAsInt(0) instanceof Integer n && (Integer) pint.applyAsInt(1) instanceof Integer a && (Integer) pint.applyAsInt(2) instanceof Integer b
                && new int[n] instanceof int[] od
                && IntStream.range(0, n).allMatch(i -> (od[i] = (int) IntStream.range(ts[3 + i], ts[3 + i] + n).filter(p -> raw[p] == 49).count()) >= 0)
                && IntStream.range(0, n).map(i -> (n - 1 - od[i]) * 8192 + i).sorted().toArray() instanceof int[] ord
                && new int[n] instanceof int[] cof && new long[2] instanceof long[] ps && new int[4] instanceof int[] cc
                && IntStream.range(0, n).allMatch(k -> (cof[ord[k] & 8191] = cc[0]) >= 0 && (ps[0] += n - 1 - (ord[k] >> 13)) >= 0
                        && (ps[0] != (long) (k + 1) * k / 2 + (long) (k + 1) * (n - k - 1) || ++cc[0] > 0))
                && new int[n] instanceof int[] s && new int[n] instanceof int[] mn
                && IntStream.range(0, n).allMatch(i -> (s[i] = pint.applyAsInt(3 + n + 2 * i)) > 0 && (mn[i] = (int) IntStream.range(ts[4 + n + 2 * i], ts[4 + n + 2 * i] + s[i]).filter(p -> raw[p] == 49).count()) >= 0)
                && new int[n + 1] instanceof int[] G && new int[8] instanceof int[] w
                && ((IntBinaryOperator) ((x, y) -> (w[0] = x) >= 0 && (w[1] = y) >= 0 && (IntStream.range(0, 64).anyMatch(z -> w[1] == 0 || ((w[2] = w[0] % w[1]) >= 0 && (w[0] = w[1]) >= 0 && (w[1] = w[2]) >= 0 && false)) || true) ? w[0] : 0)) instanceof IntBinaryOperator gcd
                && IntStream.range(0, n).allMatch(i -> (G[cof[i]] = gcd.applyAsInt(G[cof[i]], s[i])) > 0)
                && new int[n + 2] instanceof int[] ro && IntStream.range(0, n).allMatch(j -> (ro[j + 1] = ro[j] + G[j]) >= 0)
                && new int[ro[n] + 1] instanceof int[] R && new int[2000002] instanceof int[] tm && new int[n + 1] instanceof int[] pc
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, s[i]).allMatch(x -> raw[ts[4 + n + 2 * i] + x] != 49 || (R[ro[cof[i]] + x % G[cof[i]]] = 1) > 0))
                && IntStream.range(0, cc[0]).allMatch(j -> (j == 0 || (Integer) gcd.applyAsInt(G[j - 1], G[j]) instanceof Integer g
                        && IntStream.range(0, g).allMatch(r -> (tm[r] = 0) == 0)
                        && IntStream.range(0, G[j - 1]).allMatch(r -> R[ro[j - 1] + r] == 0 || (tm[r % g] = 1) > 0)
                        && IntStream.range(0, G[j]).allMatch(y -> tm[y % g] == 0 || (R[ro[j] + y] = 1) > 0))
                        && (pc[j] = (int) IntStream.range(0, G[j]).filter(y -> R[ro[j] + y] == 1).count()) >= 0)
                && new int[n] instanceof int[] mx && IntStream.range(0, n).allMatch(i -> (mx[i] = s[i] / G[cof[i]] * pc[cof[i]]) >= 0)
                && new long[n + 2] instanceof long[] fa && new long[n + 2] instanceof long[] ifa && (fa[0] = 1) > 0
                && IntStream.rangeClosed(1, n).allMatch(i -> (fa[i] = fa[i - 1] * i % M) > 0)
                && (ifa[n] = java.math.BigInteger.valueOf(fa[n]).modInverse(java.math.BigInteger.valueOf(M)).longValue()) > 0
                && IntStream.range(0, n).allMatch(k -> (ifa[n - 1 - k] = ifa[n - k] * (n - k) % M) > 0)
                && ((LongBinaryOperator) ((x, y) -> y < 0 || y > x ? 0 : fa[(int) x] * ifa[(int) y] % M * ifa[(int) (x - y)] % M)) instanceof LongBinaryOperator comb
                && LongStream.range(0, n).map(i -> (long) mx[(int) i] * 8192 + i).sorted().toArray() instanceof long[] so
                && (Long) (LongStream.range(0, n).map(pos -> (Integer) (int) (so[(int) pos] >> 13) instanceof Integer m && (Integer) (int) IntStream.range(0, n).filter(j -> mn[j] > m).count() instanceof Integer c
                        ? LongStream.rangeClosed(Math.max(0, c - (a - b)), Math.min(c, b - 1)).map(k -> comb.applyAsLong(c, k) * comb.applyAsLong(n - 1 - pos - c, b - 1 - k) % M).sum() % M : 0).sum() % M) instanceof Long ans ? ans + "\n" : "");
    }
}
