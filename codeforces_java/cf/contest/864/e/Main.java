import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) 2001 instanceof Integer w
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> o[2 + 3 * i])).mapToInt(i -> i).toArray() instanceof int[] ord
                && new int[(n + 1) * w] instanceof int[] dp && IntStream.range(1, (n + 1) * w).map(i -> dp[i] = -1).sum() <= 0
                && IntStream.rangeClosed(1, n).map(i -> (Integer) o[1 + 3 * ord[i - 1]] instanceof Integer ti && (Integer) o[2 + 3 * ord[i - 1]] instanceof Integer di && (Integer) o[3 + 3 * ord[i - 1]] instanceof Integer pi
                    ? IntStream.range(0, w).map(t -> dp[i * w + t] = Math.max(dp[(i - 1) * w + t], t >= ti && t < di && dp[(i - 1) * w + t - ti] >= 0 ? dp[(i - 1) * w + t - ti] + pi : -1)).sum() : 0).sum() > -1000000000
                && (Integer) IntStream.range(0, w).reduce((x, y) -> dp[n * w + y] > dp[n * w + x] ? y : x).getAsInt() instanceof Integer bt && new int[]{bt} instanceof int[] tt && new boolean[n + 1] instanceof boolean[] took
                && IntStream.range(0, n).map(z -> n - z).map(i -> dp[i * w + tt[0]] != dp[(i - 1) * w + tt[0]] ? (took[i] = true) ? tt[0] -= o[1 + 3 * ord[i - 1]] : 0 : 0).sum() > -1000000000
                ? dp[n * w + bt] + "\n" + IntStream.rangeClosed(1, n).filter(i -> took[i]).count() + "\n" + IntStream.rangeClosed(1, n).filter(i -> took[i]).map(i -> ord[i - 1] + 1).mapToObj(Integer::toString).collect(Collectors.joining(" ")) : "");
    }
}
