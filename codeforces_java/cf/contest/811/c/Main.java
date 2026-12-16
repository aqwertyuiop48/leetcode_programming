import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[5002] instanceof int[] first && new int[5002] instanceof int[] last && new int[5002] instanceof int[] stamp
                && new int[n + 1] instanceof int[] dp && new int[3] instanceof int[] h
                && IntStream.rangeClosed(1, n).allMatch(i -> (first[o[i]] > 0 || (first[o[i]] = i) > 0) && (last[o[i]] = i) > 0)
                && IntStream.rangeClosed(1, n).allMatch(i -> (dp[i] = dp[i - 1]) >= 0 && (h[0] = 0) == 0 && (h[1] = 1 << 30) > 0 && (h[2] = 0) == 0
                        && (IntStream.rangeClosed(1, i).allMatch(d -> (Integer) (i - d + 1) instanceof Integer l && (stamp[o[l]] == i || (stamp[o[l]] = i) > 0 && (h[0] ^= o[l]) >= 0)
                                && (h[1] = Math.min(h[1], first[o[l]])) > 0 && (h[2] = Math.max(h[2], last[o[l]])) > 0
                                && (h[1] < l || h[2] > i || (dp[i] = Math.max(dp[i], dp[l - 1] + h[0])) >= 0) && h[2] <= i) || true))
                ? dp[n] : "");
    }
}
