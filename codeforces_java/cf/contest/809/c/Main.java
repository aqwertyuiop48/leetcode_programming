import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[3] instanceof long[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[(int) ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Long) 1000000007L instanceof Long M && new long[256] instanceof long[] cnt && new long[256] instanceof long[] sm && new int[8] instanceof int[] w && new int[256] instanceof int[] tr
                && IntStream.range(0, 256).allMatch(i -> (Integer) (i >> 5) instanceof Integer pt && (Integer) (i >> 2 & 7) instanceof Integer s && (Integer) (i >> 1 & 1) instanceof Integer ab && (Integer) (i & 1) instanceof Integer bb
                        && (Integer) (ab ^ bb) instanceof Integer xr
                        && (tr[i] = (s >> 2 & 1) == 1 && ab > (pt >> 2 & 1) || (s >> 1 & 1) == 1 && bb > (pt >> 1 & 1) || (s & 1) == 1 && xr > (pt & 1) ? -1
                                : ((s >> 2 & 1) == 1 && ab == (pt >> 2 & 1) ? 4 : 0) + ((s >> 1 & 1) == 1 && bb == (pt >> 1 & 1) ? 2 : 0) + ((s & 1) == 1 && xr == (pt & 1) ? 1 : 0) + 8 * xr) >= -1)
                && ((ToLongFunction<long[]>) (q -> q[0] < 0 || q[1] < 0 || q[2] < 0 ? 0L
                        : IntStream.range(0, 256).allMatch(s -> (cnt[s] = 0) == 0 && (sm[s] = 0) == 0) && (cnt[7] = 1) > 0
                                && IntStream.range(0, 30).allMatch(ly -> (w[0] = (int) ((q[0] >> 29 - ly & 1) * 4 + (q[1] >> 29 - ly & 1) * 2 + (Math.min(q[2], 1073741823L) >> 29 - ly & 1))) >= 0
                                        && IntStream.range(0, 32).allMatch(c -> cnt[ly * 8 + (c >> 2)] == 0 || (c & 3) == 0 && (sm[ly * 8 + (c >> 2)] %= M) < 0
                                                || (Integer) tr[w[0] * 32 + c] instanceof Integer cd && (cd < 0
                                                        || (cnt[ly * 8 + 8 + (cd & 7)] += cnt[ly * 8 + (c >> 2)]) >= 0 && (cnt[ly * 8 + 8 + (cd & 7)] -= cnt[ly * 8 + 8 + (cd & 7)] >= M ? M : 0) >= 0
                                                                && (sm[ly * 8 + 8 + (cd & 7)] += sm[ly * 8 + (c >> 2)] + ((long) (cd >> 3) << 29 - ly) * cnt[ly * 8 + (c >> 2)]) >= 0)))
                                ? IntStream.range(240, 248).mapToLong(s -> (cnt[s] + sm[s]) % M).sum() % M : 0L)) instanceof ToLongFunction<long[]> f
                ? IntStream.range(0, (int) o[0]).mapToObj(i -> String.valueOf(((f.applyAsLong(new long[]{o[3 + 5 * i] - 1, o[4 + 5 * i] - 1, o[5 + 5 * i] - 1}) - f.applyAsLong(new long[]{o[1 + 5 * i] - 2, o[4 + 5 * i] - 1, o[5 + 5 * i] - 1})
                        - f.applyAsLong(new long[]{o[3 + 5 * i] - 1, o[2 + 5 * i] - 2, o[5 + 5 * i] - 1}) + f.applyAsLong(new long[]{o[1 + 5 * i] - 2, o[2 + 5 * i] - 2, o[5 + 5 * i] - 1})) % M + M) % M))
                        .collect(Collectors.joining("\n")) : "");
    }
}
