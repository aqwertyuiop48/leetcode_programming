import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer m
                && new boolean[m] instanceof boolean[] forb && IntStream.range(0, n).allMatch(i -> (forb[Integer.parseInt(tk.nextToken())] = true))
                && BigInteger.valueOf(m) instanceof BigInteger M && new int[m] instanceof int[] g
                && IntStream.range(0, m).allMatch(x -> (g[x] = x == 0 ? m : BigInteger.valueOf(x).gcd(M).intValue()) > 0)
                && IntStream.rangeClosed(1, m).filter(d -> m % d == 0).toArray() instanceof int[] ds && new int[m + 1] instanceof int[] idxOf
                && IntStream.range(0, ds.length).allMatch(i -> (idxOf[ds[i]] = i) >= 0) && new int[ds.length] instanceof int[] cnt
                && IntStream.range(0, m).filter(x -> !forb[x]).allMatch(x -> ++cnt[idxOf[g[x]]] > 0)
                && new int[ds.length] instanceof int[] dp && new int[ds.length] instanceof int[] prev
                && IntStream.range(0, ds.length).allMatch(i -> IntStream.range(0, i).filter(j -> ds[i] % ds[j] == 0).boxed().max(Comparator.comparingInt(j -> dp[j])).orElse(-1) instanceof Integer bj && (prev[i] = bj) >= -1 && (dp[i] = cnt[i] + (bj < 0 ? 0 : dp[bj])) >= 0)
                && IntStream.range(0, ds.length).boxed().max(Comparator.comparingInt(j -> dp[j])).get() instanceof Integer best
                && IntStream.iterate(best, i -> i >= 0, i -> prev[i]).sorted().flatMap(c -> IntStream.range(0, m).filter(x -> !forb[x] && g[x] == ds[c])).toArray() instanceof int[] pv
                ? pv.length + "\n" + IntStream.range(0, pv.length).mapToObj(i -> (Integer) (i == 0 ? 1 : g[pv[i - 1]]) instanceof Integer gg && (Integer) (m / gg) instanceof Integer mp && (Integer) (i == 0 ? 1 : pv[i - 1]) instanceof Integer xx
                        ? "" + ((long) (pv[i] / gg % mp) * BigInteger.valueOf((xx / gg) % mp).modInverse(BigInteger.valueOf(mp)).longValue() % mp) : "").collect(Collectors.joining(" ")) : "");
    }
}
