
import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new boolean[m] instanceof boolean[] bad && IntStream.range(0, n).allMatch(i -> bad[o[2 + i]] = true)
                && IntStream.rangeClosed(1, m).filter(d -> m % d == 0).toArray() instanceof int[] D && (Integer) D.length instanceof Integer nd
                && new int[m + 1] instanceof int[] di && IntStream.range(0, nd).allMatch(i -> (di[D[i]] = i) >= 0)
                && new ArrayList<List<Integer>>() instanceof ArrayList<List<Integer>> grp && IntStream.range(0, nd).allMatch(i -> grp.add(new ArrayList<>()))
                && IntStream.range(0, m).filter(r -> !bad[r]).allMatch(r -> grp.get(di[BigInteger.valueOf(r).gcd(BigInteger.valueOf(m)).intValue()]).add(r))
                && new int[nd] instanceof int[] dp && new int[nd] instanceof int[] nxt
                && IntStream.iterate(nd - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (nxt[i] = IntStream.range(i + 1, nd).filter(j -> D[j] % D[i] == 0).boxed().max(Comparator.comparingInt(j -> dp[j])).orElse(-1)) > -2
                        && (dp[i] = grp.get(i).size() + (nxt[i] < 0 ? 0 : dp[nxt[i]])) >= 0)
                && Stream.iterate(0, i -> i >= 0, i -> nxt[i]).flatMap(i -> grp.get(i).stream()).mapToLong(x -> x).toArray() instanceof long[] pr
                ? pr.length + "\n" + IntStream.range(0, pr.length).mapToObj(i -> i == 0 ? String.valueOf(pr[0]) : (Long) BigInteger.valueOf(pr[i - 1]).gcd(BigInteger.valueOf(m)).longValue() instanceof Long g
                        ? String.valueOf(pr[i] / g * BigInteger.valueOf(pr[i - 1] / g).modInverse(BigInteger.valueOf(m / g)).longValue() % (m / g)) : "").collect(Collectors.joining(" ")) : "");
    }
}
