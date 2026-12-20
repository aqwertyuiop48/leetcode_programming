import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Long) Long.parseLong(tk.nextToken()) instanceof Long T && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n).mapToLong(i -> Long.parseLong(tk.nextToken())).toArray() instanceof long[] a
                && (Long) LongStream.of(a).sum() instanceof Long S
                && (Long) BigInteger.valueOf(S % T).gcd(BigInteger.valueOf(T)).longValue() instanceof Long g && (Long) (T / g) instanceof Long Tg
                && (Long) (BigInteger.valueOf(S / g % Tg).modInverse(BigInteger.valueOf(Tg)).longValue()) instanceof Long inv
                && new long[]{0} instanceof long[] t
                && IntStream.range(0, n).mapToLong(i -> (i > 0 ? (t[0] += a[i]) : 0) % T) .toArray() instanceof long[] tm
                && IntStream.range(0, n).mapToLong(i -> ((tm[i] / g % Tg * inv % Tg + (tm[i] % g) * Tg) << 18) | i).sorted().toArray() instanceof long[] ks
                && IntStream.range(0, n).filter(p -> p == 0 || (ks[p] >> 18) != (ks[p - 1] >> 18)).toArray() instanceof int[] lp
                && new int[n] instanceof int[] ans && new long[]{0} instanceof long[] fi
                && IntStream.range(0, lp.length).allMatch(m -> (Long) (ks[lp[m]] >> 18) instanceof Long key && (Long) (key / Tg) instanceof Long cyc && (Long) (key % Tg) instanceof Long idx
                        && (m == 0 || (ks[lp[m - 1]] >> 18) / Tg - cyc != 0 ? (fi[0] = idx) >= 0 : true)
                        && (ans[(int) (ks[lp[m]] & 262143)] = (int) (m + 1 < lp.length && (ks[lp[m + 1]] >> 18) / Tg - cyc == 0 ? (ks[lp[m + 1]] >> 18) - key : Tg - idx + fi[0])) > 0)
                ? Arrays.stream(ans).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
