import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && t[0] instanceof String A && (Integer) Integer.parseInt(t[1]) instanceof Integer n
                && IntStream.range(0, 10).map(d -> Integer.parseInt(t[n + 2 + d])).toArray() instanceof int[] c
                && IntStream.range(0, n).map(i -> t[2 + i].length()).toArray() instanceof int[] lb && (Integer) (Math.max(A.length(), Arrays.stream(lb).max().getAsInt()) + 1) instanceof Integer L
                && new int[n * L] instanceof int[] dg && IntStream.range(0, n).allMatch(i -> IntStream.range(0, lb[i]).allMatch(p -> (dg[i * L + p] = t[2 + i].charAt(lb[i] - 1 - p) - 48) >= 0))
                && IntStream.range(0, n).map(i -> Math.max(lb[i], A.length())).toArray() instanceof int[] ml
                && IntStream.range(0, n).toArray() instanceof int[] ord && new int[n] instanceof int[] nord && new long[n + 1] instanceof long[] dp && new long[n + 1] instanceof long[] ndp && new int[11] instanceof int[] cnt
                && IntStream.of(0).peek(z -> Arrays.fill(dp, Long.MIN_VALUE)).sum() == 0 && (dp[0] = 0) == 0
                && IntStream.range(0, L).allMatch(pos -> IntStream.of(0).peek(z -> Arrays.fill(ndp, Long.MIN_VALUE)).peek(z -> Arrays.fill(cnt, 0)).sum() == 0
                        && IntStream.range(0, n).allMatch(k -> ++cnt[9 - dg[ord[k] * L + pos]] > 0) && IntStream.range(1, 11).allMatch(d -> (cnt[d] += cnt[d - 1]) >= 0)
                        && IntStream.iterate(n - 1, k -> k >= 0, k -> k - 1).allMatch(k -> (nord[--cnt[9 - dg[ord[k] * L + pos]]] = ord[k]) >= 0)
                        && (pos >= A.length() ? IntStream.of(0) : A.charAt(A.length() - 1 - pos) != '?' ? IntStream.of(A.charAt(A.length() - 1 - pos) - 48) : IntStream.rangeClosed(pos == A.length() - 1 && A.length() > 1 ? 1 : 0, 9))
                        .allMatch(d -> new long[2] instanceof long[] cs && IntStream.range(0, n).allMatch(i -> (Integer) (d + dg[i * L + pos]) instanceof Integer s && (cs[0] += pos < ml[i] || s > 0 ? c[s % 10] : 0) + (cs[1] += s >= 10 ? 1 : 0) >= 0)
                                && IntStream.rangeClosed(0, n).allMatch(k -> (dp[k] == Long.MIN_VALUE || (ndp[(int) cs[1]] = Math.max(ndp[(int) cs[1]], dp[k] + cs[0])) > Long.MIN_VALUE)
                                        && (k == n || (Integer) (d + dg[ord[k] * L + pos]) instanceof Integer s && (cs[0] += (pos < ml[ord[k]] || s + 1 > 0 ? c[(s + 1) % 10] : 0) - (pos < ml[ord[k]] || s > 0 ? c[s % 10] : 0)) + (cs[1] += (s + 1 >= 10 ? 1 : 0) - (s >= 10 ? 1 : 0)) > Long.MIN_VALUE)))
                        && IntStream.of(0).peek(z -> System.arraycopy(ndp, 0, dp, 0, n + 1)).peek(z -> System.arraycopy(nord, 0, ord, 0, n)).sum() == 0)
                ? Arrays.stream(dp).max().getAsLong() : "");
    }
}
