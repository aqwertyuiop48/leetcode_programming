import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[1] instanceof Integer q
                && new long[4 * q] instanceof long[] ev && new long[4 * q] instanceof long[] res
                && IntStream.range(0, q).allMatch(i -> (Integer) (int) o[2 + n + 4 * i] instanceof Integer l && (Integer) (int) o[3 + n + 4 * i] instanceof Integer d && (Integer) (int) o[4 + n + 4 * i] instanceof Integer r && (Integer) (int) o[5 + n + 4 * i] instanceof Integer u
                        && (ev[4 * i] = ((long) (l - 1) << 40) | ((long) (d - 1) << 20) | 0) >= 0 && (ev[4 * i + 1] = ((long) (l - 1) << 40) | ((long) u << 20) | 0) >= 0 && (ev[4 * i + 2] = ((long) r << 40) | ((long) (d - 1) << 20) | 0) >= 0 && (ev[4 * i + 3] = ((long) r << 40) | ((long) u << 20) | 0) >= 0)
                && IntStream.range(0, 4 * q).mapToLong(i -> ((ev[i] >> 40) << 20) | i).sorted().mapToInt(k -> (int) (k & 1048575)).toArray() instanceof int[] ord
                && new int[n + 2] instanceof int[] bit && new int[]{0} instanceof int[] cur
                && IntStream.range(0, 4 * q).allMatch(z -> (Integer) ord[z] instanceof Integer i && (Integer) (int) (ev[i] >> 40) instanceof Integer x && (Integer) (int) (ev[i] >> 20 & 1048575) instanceof Integer y
                        && IntStream.rangeClosed(cur[0] + 1, x).allMatch(j -> IntStream.iterate((int) o[1 + j], t -> t <= n, t -> t + (t & -t)).allMatch(t -> bit[t]++ >= 0)) && (cur[0] = Math.max(cur[0], x)) >= 0
                        && (res[i] = IntStream.iterate(y, t -> t > 0, t -> t - (t & -t)).map(t -> bit[t]).sum()) >= 0)
                ? IntStream.range(0, q).mapToObj(i -> (Long) (long) (o[2 + n + 4 * i]) instanceof Long l && (Long) o[3 + n + 4 * i] instanceof Long d && (Long) o[4 + n + 4 * i] instanceof Long r && (Long) o[5 + n + 4 * i] instanceof Long u
                        && (Long) (long) n instanceof Long N
                        ? String.valueOf(N * (N - 1) / 2 - ((l - 1) * (l - 2) / 2 + (N - r) * (N - r - 1) / 2 + (d - 1) * (d - 2) / 2 + (N - u) * (N - u - 1) / 2)
                                + (res[4 * i] * (res[4 * i] - 1) / 2) + (((l - 1) - res[4 * i + 1]) * ((l - 1) - res[4 * i + 1] - 1) / 2) + (((d - 1) - res[4 * i + 2]) * ((d - 1) - res[4 * i + 2] - 1) / 2)
                                + (((N - u) - (r - res[4 * i + 3])) * ((N - u) - (r - res[4 * i + 3]) - 1) / 2)) : "").collect(Collectors.joining("\n")) : "");
    }
}
