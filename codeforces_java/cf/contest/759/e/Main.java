import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new String(raw).trim() instanceof String all && (Integer) o[0] instanceof Integer n
                && new BigInteger[]{new BigInteger(all.substring(Math.max(all.lastIndexOf(10), Math.max(all.lastIndexOf(32), all.lastIndexOf(9))) + 1).trim())} instanceof BigInteger[] M && new long[][]{{1}} instanceof long[][] H
                && IntStream.range(0, n).allMatch(i -> (Integer) o[n + i] instanceof Integer b && H[0] instanceof long[] dp && new long[dp.length + 1] instanceof long[] pre
                        && IntStream.range(0, dp.length).allMatch(c -> (pre[c + 1] = (pre[c] + dp[c]) % 1000000007L) >= 0)
                        && (H[0] = IntStream.range(0, dp.length + b).mapToLong(c -> (pre[Math.min(c + 1, dp.length)] - pre[Math.max(0, c - b)] + 1000000007L) % 1000000007L).toArray()) != null
                        && (i == n - 1 || (Integer) o[1 + i] instanceof Integer a && (a == 1 || BigInteger.valueOf(a) instanceof BigInteger A && M[0].divideAndRemainder(A) instanceof BigInteger[] qr && (Integer) qr[1].intValue() instanceof Integer d
                            && (M[0] = qr[0]) != null && H[0] instanceof long[] cur && (H[0] = IntStream.range(0, Math.max(1, (cur.length - d + a - 1) / a)).mapToLong(k -> (long) k * a + d < cur.length ? cur[k * a + d] : 0).toArray()) != null)))
                ? M[0].compareTo(BigInteger.valueOf(H[0].length)) < 0 ? H[0][M[0].intValue()] : 0 : "");
    }
}
