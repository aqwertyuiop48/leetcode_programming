import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2] instanceof Integer q && (Integer) (((1 << k) + 63) >> 6) instanceof Integer W
                && new long[k + q + 1][W] instanceof long[][] f && new int[n * k] instanceof int[] pm && new int[n * k] instanceof int[] pv && new int[1] instanceof int[] cnt && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, k).allMatch(s -> IntStream.range(0, 1 << k).allMatch(m -> (f[s][m >> 6] |= ((m >> s) & 1) == 1 ? 1L << (m & 63) : 0L) * 0 == 0))
                && IntStream.range(0, n).allMatch(j -> IntStream.range(0, k).boxed().sorted((s, t) -> Integer.compare(o[3 + t * n + j], o[3 + s * n + j])).mapToInt(Integer::intValue).toArray() instanceof int[] ordj
                        && IntStream.range(0, k).allMatch(i -> (pv[j * k + i] = o[3 + ordj[i] * n + j]) > 0 && (pm[j * k + i] = (i > 0 ? pm[j * k + i - 1] : 0) | 1 << ordj[i]) > 0))
                && (cnt[0] = k) > 0
                && IntStream.range(0, q).allMatch(i -> (Integer) o[3 + k * n + 3 * i] instanceof Integer ty && (Integer) (o[4 + k * n + 3 * i] - 1) instanceof Integer x && (Integer) (o[5 + k * n + 3 * i] - 1) instanceof Integer y
                        && (ty == 3 ? sb.append((Integer) IntStream.range(0, k).filter(t -> ((f[x][pm[y * k + t] >> 6] >>> (pm[y * k + t] & 63)) & 1) == 1).findFirst().getAsInt() instanceof Integer fi ? pv[y * k + fi] : 0).append('\n') != null
                                : (Integer) cnt[0]++ instanceof Integer id && IntStream.range(0, W).allMatch(w -> (f[id][w] = ty == 1 ? f[x][w] | f[y][w] : f[x][w] & f[y][w]) * 0 == 0)))
                ? sb : "");
    }
}
