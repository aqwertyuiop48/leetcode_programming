import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) (n + 1) instanceof Integer W
                && new short[W * W] instanceof short[] dp && new int[100003] instanceof int[] val && new int[7] instanceof int[] md && new int[3] instanceof int[] h
                && new int[n + 1] instanceof int[] r && IntStream.rangeClosed(1, n).allMatch(e -> (r[e] = o[e] % 7) >= 0)
                && IntStream.range(0, 100003).allMatch(v -> (val[v] = -1) < 0)
                && IntStream.range(0, n).allMatch(m -> IntStream.range(0, 7).allMatch(v -> (md[v] = -1) < 0) && (Integer) (m == 0 ? 0 : (int) dp[m]) instanceof Integer any
                        && IntStream.range(1, m).filter(e -> (val[o[e]] = Math.max(val[o[e]], dp[e * W + m])) >= 0 && (md[r[e]] = Math.max(md[r[e]], dp[e * W + m])) >= 0).count() >= 0
                        && (h[1] = IntStream.rangeClosed(m + 1, n).map(k -> (dp[m * W + k] = (short) (h[0] = 1 + Math.max(Math.max(any, md[r[k]]), Math.max(val[o[k]], Math.max(val[o[k] - 1], val[o[k] + 1]))))) > 0
                                && (val[o[k]] = Math.max(val[o[k]], h[0])) >= 0 && (md[r[k]] = Math.max(md[r[k]], h[0])) >= 0 ? h[0] : 0).max().orElse(0)) >= 0
                        && (m == 0 || (h[2] = Math.max(h[2], h[1])) >= 0)
                        && IntStream.rangeClosed(1, n).filter(e -> (val[o[e]] = -1) < 0).count() >= 0)
                ? h[2] : "");
    }
}
