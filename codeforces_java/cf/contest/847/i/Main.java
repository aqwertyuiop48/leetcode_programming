
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Long) (long) o[2] instanceof Long q && (Long) (long) o[3] instanceof Long p
                && new String(raw).trim().split("\\s+") instanceof String[] tk && (Integer) (m + 2) instanceof Integer W
                && new int[(n + 2) * W] instanceof int[] g && new int[(n + 2) * W] instanceof int[] seen && new int[(n + 2) * W] instanceof int[] dist && new int[(n + 2) * W] instanceof int[] qu
                && new long[(n + 2) * W] instanceof long[] sum && new long[2] instanceof long[] bs && new int[8] instanceof int[] h
                && IntStream.range(0, (n + 2) * W).allMatch(t -> (g[t] = (t / W == 0 || t / W == n + 1 || t % W == 0 || t % W == m + 1) ? -1 : tk[4 + t / W - 1].charAt(t % W - 1) == '*' ? -1 : tk[4 + t / W - 1].charAt(t % W - 1) == '.' ? 0 : tk[4 + t / W - 1].charAt(t % W - 1) - 64) > -5)
                && ((IntPredicate) (t -> g[t] >= 0 && seen[t] != h[2] && (seen[t] = h[2]) > 0 && (dist[t] = dist[h[4]] + 1) > 0 && (qu[h[1]++] = t) >= 0)) instanceof IntPredicate vis
                && IntStream.range(0, (n + 2) * W).filter(s -> g[s] > 0).allMatch(s -> ++h[2] > 0 && (seen[s] = h[2]) > 0 && (dist[s] = 0) == 0 && (qu[0] = s) >= 0 && (h[0] = 0) == 0 && (h[1] = 1) > 0 && (bs[0] = q * g[s]) > 0
                        && (IntStream.range(0, 1500).anyMatch(z -> h[0] >= h[1] || ((h[4] = qu[h[0]++]) >= 0 && (bs[1] = bs[0] >> dist[h[4]]) == 0 || (sum[h[4]] += bs[1]) < 0
                                || (vis.test(h[4] + 1) | vis.test(h[4] - 1) | vis.test(h[4] + W) | vis.test(h[4] - W)) && false)) || true))
                ? Arrays.stream(sum).filter(v -> v > p).count() : "");
    }
}
