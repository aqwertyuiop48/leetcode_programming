import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n] instanceof int[] vis && new int[n + 1] instanceof int[] lens && new int[]{-1, 0, 0, 0} instanceof int[] st
                && IntStream.range(0, 3 * n + 5).map(z -> 1 & (st[0] >= 0 ? (vis[st[0]] == 0 ? ((vis[st[0]] = 1) | (st[1]++) | (st[0] = o[1 + st[0]] - 1)) : ((lens[st[3]++] = st[1]) | (st[1] = 0) | (st[0] = -1)))
                        : (st[2] < n ? ((vis[st[2]] == 0 ? (st[0] = st[2]) : 0) | (st[2]++)) : 0))).sum() >= 0
                && Arrays.stream(lens, 0, st[3]).sorted().toArray() instanceof int[] sl
                ? Arrays.stream(sl).mapToLong(x -> (long) x * x).sum() + (sl.length >= 2 ? 2L * sl[sl.length - 1] * sl[sl.length - 2] : 0L) : "");
    }
}
