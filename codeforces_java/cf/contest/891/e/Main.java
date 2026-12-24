import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && Long.valueOf(o[1]) instanceof Long k && new long[n + 2] instanceof long[] q && (q[0] = 1) == 1
                && IntStream.range(0, n).filter(i -> Long.valueOf(o[2 + i]) instanceof Long a && IntStream.range(0, i + 2).filter(t -> (q[i + 1 - t] = ((q[i + 1 - t] * a - (t < i + 1 ? q[i - t] : 0)) % 1000000007L + 1000000007L) % 1000000007L) < 0).count() == 0).count() >= 0
                && Long.valueOf(BigInteger.valueOf(n).modInverse(BigInteger.valueOf(1000000007L)).longValue()) instanceof Long inv && new long[]{1, 1, 0} instanceof long[] z
                && IntStream.rangeClosed(1, n).filter(j -> (z[0] = z[0] * (((k - j + 1) % 1000000007L + 1000000007L) % 1000000007L) % 1000000007L) < 0 | (z[1] = z[1] * inv % 1000000007L) < 0 | (z[2] = (z[2] + q[j] * z[0] % 1000000007L * z[1]) % 1000000007L) < 0).count() >= 0
                ? (1000000007L - z[2]) % 1000000007L : "");
    }
}
