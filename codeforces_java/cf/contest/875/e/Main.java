import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Long.valueOf(v[1]) instanceof Long s1 && Long.valueOf(v[2]) instanceof Long s2
            && new long[]{0, 0} instanceof long[] g
            && ((LongPredicate) d -> (g[0] = v[2 + n] - d) * 0 + (g[1] = v[2 + n] + d) * 0 == 0
                && IntStream.range(1, n).map(j -> Integer.valueOf(n - j) instanceof Integer i
                    ? (g[0] <= v[2 + i] && v[2 + i] <= g[1] ? (int) ((g[0] = v[2 + i] - d) * 0 + (g[1] = v[2 + i] + d) * 0) : (int) ((g[0] = Math.max(g[0], v[2 + i] - d)) * 0 + (g[1] = Math.min(g[1], v[2 + i] + d)) * 0)) : 0).sum() * 0 == 0
                && Math.abs(s1 - s2) <= d && (g[0] <= s1 && s1 <= g[1] || g[0] <= s2 && s2 <= g[1])) instanceof LongPredicate ok
            && new long[]{Math.abs(s1 - s2), 1000000000} instanceof long[] bs
            && IntStream.range(0, 40).map(z -> bs[0] < bs[1] ? (ok.test((bs[0] + bs[1]) / 2) ? (int) (bs[1] = (bs[0] + bs[1]) / 2) : (int) (bs[0] = (bs[0] + bs[1]) / 2 + 1)) : 0).sum() * 0 == 0
            ? bs[0] : "");
    }
}
