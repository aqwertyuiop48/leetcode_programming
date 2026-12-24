import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && Integer.valueOf(v[1]) instanceof Integer k
            && IntStream.range(0, n + 2).map(i -> i >= 1 && i <= n ? v[1 + i] : 0).toArray() instanceof int[] a
            && new int[n + 2] instanceof int[] cnt
            && new long[][]{IntStream.range(0, n + 1).mapToLong(i -> i == 0 ? 0L : 1000000000000L).toArray(), new long[n + 1]} instanceof long[][] dps
            && Integer.valueOf(2 * Integer.highestOneBit(n)) instanceof Integer maxId
            && new int[2 * maxId] instanceof int[] TL
            && new int[2 * maxId] instanceof int[] TR
            && new int[2 * maxId] instanceof int[] TO
            && new int[2 * maxId] instanceof int[] TP
            && new int[]{1, 0} instanceof int[] cur
            && new long[]{0, 0} instanceof long[] st
            && IntStream.rangeClosed(1, k).filter(j ->
                dps[j & 1] instanceof long[] cu
                && dps[1 - (j & 1)] instanceof long[] pr
                && IntStream.range(0, n + 2).filter(x -> (cnt[x] = 0) == 0).count() >= 0
                && (cur[0] = 1) + (cur[1] = 0) >= 0
                && (st[0] = 0) == 0
                && (TL[1] = j) + (TR[1] = n) + (TO[1] = j - 1) + (TP[1] = j == 1 ? 0 : n - 1) >= 0
                && IntStream.range(1, maxId).filter(id -> TL[id] > TR[id]
                    ? (TL[2 * id] = 1) + (TR[2 * id] = 0) + (TL[2 * id + 1] = 1) + (TR[2 * id + 1] = 0) >= 0
                    : Integer.valueOf((TL[id] + TR[id]) >> 1) instanceof Integer mid
                    && Integer.valueOf(TO[id]) instanceof Integer lo
                    && Integer.valueOf(Math.min(mid - 1, TP[id])) instanceof Integer hi
                    && new int[]{cur[0], cur[1], lo, mid, Math.max(0, mid - cur[1]), Math.max(0, mid - cur[1]) + Math.max(0, cur[0] - lo), Math.max(0, mid - cur[1]) + Math.max(0, cur[0] - lo) + Math.max(0, cur[1] - mid), Math.max(0, mid - cur[1]) + Math.max(0, cur[0] - lo) + Math.max(0, cur[1] - mid) + Math.max(0, lo - cur[0]), Math.max(0, mid - cur[1]) + Math.max(0, cur[0] - lo) + Math.max(0, cur[1] - mid) + Math.max(0, lo - cur[0]) + hi - lo + 1} instanceof int[] z
                    && (st[1] = Long.MAX_VALUE) > 0
                    && IntStream.range(0, z[8]).mapToLong(q -> q < z[4] ? (st[0] += cnt[a[z[1] + 1 + q]]++)
                        : q < z[5] ? (st[0] += cnt[a[z[0] - 1 - q + z[4]]]++)
                        : q < z[6] ? (st[0] -= --cnt[a[z[1] - q + z[5]]])
                        : q < z[7] ? (st[0] -= --cnt[a[z[0] + q - z[6]]])
                        : (st[1] = Math.min(st[1], (pr[z[2] + q - z[7]] + (st[0] -= --cnt[a[z[2] + q - z[7]]])) * 1048576L + z[2] + q - z[7]))).sum() != 12345678987L
                    && Integer.valueOf((int) (st[1] & 1048575)) instanceof Integer bi
                    && (cu[mid] = st[1] >> 20) >= 0
                    && (TL[2 * id] = TL[id]) + (TR[2 * id] = mid - 1) + (TO[2 * id] = lo) + (TP[2 * id] = bi)
                        + (TL[2 * id + 1] = mid + 1) + (TR[2 * id + 1] = TR[id]) + (TO[2 * id + 1] = bi) + (TP[2 * id + 1] = TP[id]) >= 0
                    && (cur[0] = hi + 1) + (cur[1] = mid) > 0).count() >= 0).count() >= 0
            ? String.valueOf(dps[k & 1][n])
            : "");
    }
}
