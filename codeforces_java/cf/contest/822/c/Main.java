import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer x
                && IntStream.range(0, n).mapToLong(i -> ((long) (2 * o[2 + 3 * i]) << 18) | i).toArray() instanceof long[] ev0
                && IntStream.range(0, n).mapToLong(i -> ((long) (2 * o[3 + 3 * i] + 1) << 18) | i).toArray() instanceof long[] ev1
                && LongStream.concat(Arrays.stream(ev0), Arrays.stream(ev1)).sorted().toArray() instanceof long[] ev
                && new int[x + 1] instanceof int[] best && Arrays.stream(new int[]{0}).map(z -> 0).sum() == 0
                && IntStream.rangeClosed(0, x).allMatch(i -> (best[i] = Integer.MAX_VALUE) > 0)
                && new long[]{Long.MAX_VALUE} instanceof long[] ans
                && IntStream.range(0, 2 * n).allMatch(e -> (Integer) (int) (ev[e] & 262143) instanceof Integer id
                        && (Integer) (o[3 + 3 * id] - o[2 + 3 * id] + 1) instanceof Integer d
                        && ((ev[e] >> 18 & 1) == 0
                                ? d >= x || best[x - d] == Integer.MAX_VALUE || (ans[0] = Math.min(ans[0], (long) best[x - d] + o[4 + 3 * id])) > 0 || true
                                : d > x || (best[d] = Math.min(best[d], o[4 + 3 * id])) > 0 || true))
                ? (ans[0] == Long.MAX_VALUE ? -1 : ans[0]) + "\n" : "");
    }
}
