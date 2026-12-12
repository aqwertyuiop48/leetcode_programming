import java.math.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && Arrays.copyOfRange(o, 1, n + 1) instanceof int[] a
                && (Integer) Arrays.stream(a).reduce(0, (x, y) -> BigInteger.valueOf(x).gcd(BigInteger.valueOf(y)).intValue()) instanceof Integer g
                && Arrays.stream(a).map(x -> x & 1).toArray() instanceof int[] pr && new int[]{0} instanceof int[] cnt
                && IntStream.range(0, n - 1).allMatch(i -> pr[i] == 0 || ((cnt[0] += pr[i + 1] == 1 ? 1 : 2) > 0 && (pr[i] = 0) == 0 && (pr[i + 1] = 0) == 0))
                && (pr[n - 1] == 0 || (cnt[0] += 2) > 0)
                ? "YES\n" + (g > 1 ? 0 : cnt[0]) + "\n" : "");
    }
}
