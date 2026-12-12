import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[n + 1] instanceof Integer q
                && (Integer) ((int) Math.sqrt(n) + 1) instanceof Integer B
                && new int[n + 2] instanceof int[] dp && new int[]{-1} instanceof int[] ck && new int[q] instanceof int[] ans
                && IntStream.range(0, q).boxed().sorted(Comparator.comparingInt((Integer i) -> o[n + 3 + 2 * i])).mapToInt(Integer::intValue).toArray() instanceof int[] ord
                && Arrays.stream(ord).allMatch(i -> (Integer) o[n + 2 + 2 * i] instanceof Integer p && (Integer) o[n + 3 + 2 * i] instanceof Integer k
                        && (k > B
                                ? (ans[i] = (int) IntStream.iterate(p, pp -> pp <= n, pp -> pp + o[pp] + k).count()) >= 0
                                : (ck[0] == k || (IntStream.iterate(n, j -> j >= 1, j -> j - 1).allMatch(j -> (dp[j] = j + o[j] + k > n ? 1 : 1 + dp[j + o[j] + k]) > 0) && (ck[0] = k) > 0))
                                        && (ans[i] = dp[p]) >= 0))
                ? IntStream.range(0, q).mapToObj(i -> String.valueOf(ans[i])).collect(Collectors.joining("\n")) + "\n" : "");
    }
}
