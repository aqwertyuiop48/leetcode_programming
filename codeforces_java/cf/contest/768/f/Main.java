import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer f && (Integer) sc.nextInt() instanceof Integer w && (Integer) sc.nextInt() instanceof Integer h
                && new long[200005] instanceof long[] fa && (fa[0] = 1) > 0 && IntStream.range(1, 200005).allMatch(i -> (fa[i] = fa[i - 1] * i % 1000000007L) > 0)
                && new long[200005] instanceof long[] fi && (fi[200004] = BigInteger.valueOf(fa[200004]).modInverse(BigInteger.valueOf(1000000007L)).longValue()) > 0
                && IntStream.iterate(200004, i -> i > 0, i -> i - 1).allMatch(i -> (fi[i - 1] = fi[i] * i % 1000000007L) > 0)
                && (IntBinaryOperator) ((nn, kk) -> nn < 0 || kk < 0 || kk > nn ? 0 : (int) (fa[nn] * fi[kk] % 1000000007L * fi[nn - kk] % 1000000007L)) instanceof IntBinaryOperator C
                && (IntToLongFunction) (hh -> f == 0 ? (w > hh ? 1 : 0) : w == 0 ? 1 : LongStream.rangeClosed(1, f).map(i -> LongStream.of(i - 1, i, i + 1).filter(j -> j >= 1 && (long) j * (hh + 1) <= w)
                        .map(j -> (long) C.applyAsInt(f - 1, (int) i - 1) * C.applyAsInt((int) (w - j * hh - 1), (int) j - 1) % 1000000007L * (j == i ? 2 : 1) % 1000000007L).sum() % 1000000007L).sum() % 1000000007L) instanceof IntToLongFunction cnt
                ? cnt.applyAsLong(h) * BigInteger.valueOf(cnt.applyAsLong(0)).modInverse(BigInteger.valueOf(1000000007L)).longValue() % 1000000007L : "");
    }
}
