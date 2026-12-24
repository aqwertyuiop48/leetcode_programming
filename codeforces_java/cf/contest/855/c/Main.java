import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Long) o[1] instanceof Long m && (Long) o[2 * n] instanceof Long k && (Integer) (int) o[2 * n + 1] instanceof Integer x && (Long) 1000000007L instanceof Long M
                && new int[n + 1] instanceof int[] head && new int[2 * n] instanceof int[] nxt && new int[2 * n] instanceof int[] to && new int[n + 1] instanceof int[] par && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] cnt
                && IntStream.range(0, n - 1).filter(i -> (to[2 * i + 1] = (int) o[2 + 2 * i + 1]) + (nxt[2 * i + 1] = head[(int) o[2 + 2 * i]]) + (head[(int) o[2 + 2 * i]] = 2 * i + 1) + (to[2 * i + 2] = (int) o[2 + 2 * i]) + (nxt[2 * i + 2] = head[(int) o[2 + 2 * i + 1]]) + (head[(int) o[2 + 2 * i + 1]] = 2 * i + 2) < 0).count() == 0
                && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> (Integer) ord[i] instanceof Integer v && IntStream.iterate(head[v], e -> e != 0, e -> nxt[e]).filter(e -> to[e] != par[v] && (par[to[e]] = v) >= 0 && (ord[cnt[0]++] = to[e]) < 0).count() == 0)
                && new long[(n + 1) * 33] instanceof long[] dp
                && IntStream.rangeClosed(1, n).filter(v -> (dp[v * 33 + 0 * 11] = (k - 1) % M) + (dp[v * 33 + 11 + 1] = 1) + (dp[v * 33 + 22] = (m - k) % M) < 0).count() == 0
                && (Integer) ((x + 1) * (x + 2) / 2) instanceof Integer P && IntStream.range(0, P).map(r -> (int) ((Math.sqrt(8 * r + 1) - 1) / 2)).toArray() instanceof int[] PA && IntStream.range(0, 3 * P).map(t -> t / P * 11 + PA[t % P]).toArray() instanceof int[] IA && IntStream.range(0, 3 * P).map(t -> t / P * 11 + (t % P - PA[t % P] * (PA[t % P] + 1) / 2)).toArray() instanceof int[] IJ && IntStream.range(0, 3 * P).map(t -> t / P * 11 + PA[t % P] - (t % P - PA[t % P] * (PA[t % P] + 1) / 2)).toArray() instanceof int[] IC && new long[33] instanceof long[] cs && new long[33] instanceof long[] tm
                && IntStream.range(0, n - 1).allMatch(ii -> (Integer) ord[n - 1 - ii] instanceof Integer v && (Integer) par[v] instanceof Integer p
                        && IntStream.range(0, 33).filter(i -> (cs[i] = i / 11 == 1 ? dp[v * 33 + i % 11] : i / 11 == 0 ? dp[v * 33 + i % 11] + dp[v * 33 + 11 + i % 11] + dp[v * 33 + 22 + i % 11] : dp[v * 33 + i % 11] + dp[v * 33 + 22 + i % 11]) < 0).count() == 0
                        && IntStream.range(0, 3 * P).filter(t -> (tm[IA[t]] = (tm[IA[t]] + dp[p * 33 + IJ[t]] * cs[IC[t]]) % M) < 0).count() == 0
                        && IntStream.range(0, 33).filter(i -> (dp[p * 33 + i] = tm[i]) + (tm[i] = 0) < 0).count() == 0)
                ? IntStream.range(0, 3).mapToLong(s -> IntStream.rangeClosed(0, x).mapToLong(j -> dp[33 + s * 11 + j]).sum()).sum() % M : "");
    }
}
