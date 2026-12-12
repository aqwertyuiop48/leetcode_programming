import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] stt
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((stt[1] = stt[1] * 10 + x - 48) | (stt[2] = 1)) < 0 : x == 45 ? (stt[3] = 1) < 0 : stt[2] == 1 && ((o[stt[0]++] = stt[3] == 1 ? -stt[1] : stt[1]) | (stt[1] = 0) | (stt[2] = 0) | (stt[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && (Integer) Integer.highestOneBit(Math.max(2, 2 * n - 1)) instanceof Integer SZ
                && new long[2 * SZ * 10] instanceof long[] cnt && new long[2 * SZ] instanceof long[] sum && new int[2 * SZ * 10] instanceof int[] mp && new boolean[2 * SZ] instanceof boolean[] lz
                && new int[2 * SZ] instanceof int[] nl && new int[2 * SZ] instanceof int[] nr
                && IntStream.range(0, 2 * SZ).allMatch(i -> IntStream.range(0, 10).allMatch(d -> (mp[i * 10 + d] = d) >= 0))
                && IntStream.range(0, SZ).allMatch(i -> (nl[SZ + i] = i) >= 0 && (nr[SZ + i] = i) >= 0
                        && (i >= n || IntStream.iterate(o[2 + i], v -> v > 0, v -> v / 10).reduce(1, (pw, v) -> (int) ((cnt[(SZ + i) * 10 + v % 10] += pw) * 0) + pw * 10) >= 0)
                        && (sum[SZ + i] = i < n ? o[2 + i] : 0) >= 0)
                && IntStream.iterate(SZ - 1, i -> i >= 1, i -> i - 1).allMatch(i -> (nl[i] = nl[2 * i]) >= 0 && (nr[i] = nr[2 * i + 1]) >= 0 && (sum[i] = sum[2 * i] + sum[2 * i + 1]) >= 0
                        && IntStream.range(0, 10).allMatch(d -> (cnt[i * 10 + d] = cnt[2 * i * 10 + d] + cnt[(2 * i + 1) * 10 + d]) >= 0))
                && new int[4] instanceof int[] qq && new long[]{0} instanceof long[] acc && new long[10] instanceof long[] tmp && new long[1] instanceof long[] ns
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] AM && new IntUnaryOperator[2] instanceof IntUnaryOperator[] F
                && (AM[0] = (ch, par) -> (ns[0] = 0) == 0 && (tmp[0] = 0) == 0 && (tmp[1] = 0) == 0 && (tmp[2] = 0) == 0 && (tmp[3] = 0) == 0 && (tmp[4] = 0) == 0 && (tmp[5] = 0) == 0 && (tmp[6] = 0) == 0 && (tmp[7] = 0) == 0 && (tmp[8] = 0) == 0 && (tmp[9] = 0) == 0
                        && (tmp[mp[par * 10 + 0]] += cnt[ch * 10 + 0]) >= 0 && (ns[0] += (long) mp[par * 10 + 0] * cnt[ch * 10 + 0]) >= 0 && (tmp[mp[par * 10 + 1]] += cnt[ch * 10 + 1]) >= 0 && (ns[0] += (long) mp[par * 10 + 1] * cnt[ch * 10 + 1]) >= 0 && (tmp[mp[par * 10 + 2]] += cnt[ch * 10 + 2]) >= 0 && (ns[0] += (long) mp[par * 10 + 2] * cnt[ch * 10 + 2]) >= 0 && (tmp[mp[par * 10 + 3]] += cnt[ch * 10 + 3]) >= 0 && (ns[0] += (long) mp[par * 10 + 3] * cnt[ch * 10 + 3]) >= 0 && (tmp[mp[par * 10 + 4]] += cnt[ch * 10 + 4]) >= 0 && (ns[0] += (long) mp[par * 10 + 4] * cnt[ch * 10 + 4]) >= 0 && (tmp[mp[par * 10 + 5]] += cnt[ch * 10 + 5]) >= 0 && (ns[0] += (long) mp[par * 10 + 5] * cnt[ch * 10 + 5]) >= 0 && (tmp[mp[par * 10 + 6]] += cnt[ch * 10 + 6]) >= 0 && (ns[0] += (long) mp[par * 10 + 6] * cnt[ch * 10 + 6]) >= 0 && (tmp[mp[par * 10 + 7]] += cnt[ch * 10 + 7]) >= 0 && (ns[0] += (long) mp[par * 10 + 7] * cnt[ch * 10 + 7]) >= 0 && (tmp[mp[par * 10 + 8]] += cnt[ch * 10 + 8]) >= 0 && (ns[0] += (long) mp[par * 10 + 8] * cnt[ch * 10 + 8]) >= 0 && (tmp[mp[par * 10 + 9]] += cnt[ch * 10 + 9]) >= 0 && (ns[0] += (long) mp[par * 10 + 9] * cnt[ch * 10 + 9]) >= 0
                        && (cnt[ch * 10 + 0] = tmp[0]) >= 0 && (mp[ch * 10 + 0] = mp[par * 10 + mp[ch * 10 + 0]]) >= 0 && (cnt[ch * 10 + 1] = tmp[1]) >= 0 && (mp[ch * 10 + 1] = mp[par * 10 + mp[ch * 10 + 1]]) >= 0 && (cnt[ch * 10 + 2] = tmp[2]) >= 0 && (mp[ch * 10 + 2] = mp[par * 10 + mp[ch * 10 + 2]]) >= 0 && (cnt[ch * 10 + 3] = tmp[3]) >= 0 && (mp[ch * 10 + 3] = mp[par * 10 + mp[ch * 10 + 3]]) >= 0 && (cnt[ch * 10 + 4] = tmp[4]) >= 0 && (mp[ch * 10 + 4] = mp[par * 10 + mp[ch * 10 + 4]]) >= 0 && (cnt[ch * 10 + 5] = tmp[5]) >= 0 && (mp[ch * 10 + 5] = mp[par * 10 + mp[ch * 10 + 5]]) >= 0 && (cnt[ch * 10 + 6] = tmp[6]) >= 0 && (mp[ch * 10 + 6] = mp[par * 10 + mp[ch * 10 + 6]]) >= 0 && (cnt[ch * 10 + 7] = tmp[7]) >= 0 && (mp[ch * 10 + 7] = mp[par * 10 + mp[ch * 10 + 7]]) >= 0 && (cnt[ch * 10 + 8] = tmp[8]) >= 0 && (mp[ch * 10 + 8] = mp[par * 10 + mp[ch * 10 + 8]]) >= 0 && (cnt[ch * 10 + 9] = tmp[9]) >= 0 && (mp[ch * 10 + 9] = mp[par * 10 + mp[ch * 10 + 9]]) >= 0
                        && (sum[ch] = ns[0]) >= 0 && (lz[ch] = true) ? 0 : 0) != null
                && (F[0] = nd -> nr[nd] < qq[0] || nl[nd] > qq[1] ? 0
                        : nl[nd] >= qq[0] && nr[nd] <= qq[1]
                                ? (sum[nd] += (long) (qq[3] - qq[2]) * cnt[nd * 10 + qq[2]]) >= Long.MIN_VALUE && (cnt[nd * 10 + qq[3]] += cnt[nd * 10 + qq[2]]) >= 0 && (cnt[nd * 10 + qq[2]] = 0) == 0
                                        && (mp[nd * 10 + 0] != qq[2] || (mp[nd * 10 + 0] = qq[3]) >= 0) && (mp[nd * 10 + 1] != qq[2] || (mp[nd * 10 + 1] = qq[3]) >= 0) && (mp[nd * 10 + 2] != qq[2] || (mp[nd * 10 + 2] = qq[3]) >= 0) && (mp[nd * 10 + 3] != qq[2] || (mp[nd * 10 + 3] = qq[3]) >= 0) && (mp[nd * 10 + 4] != qq[2] || (mp[nd * 10 + 4] = qq[3]) >= 0) && (mp[nd * 10 + 5] != qq[2] || (mp[nd * 10 + 5] = qq[3]) >= 0) && (mp[nd * 10 + 6] != qq[2] || (mp[nd * 10 + 6] = qq[3]) >= 0) && (mp[nd * 10 + 7] != qq[2] || (mp[nd * 10 + 7] = qq[3]) >= 0) && (mp[nd * 10 + 8] != qq[2] || (mp[nd * 10 + 8] = qq[3]) >= 0) && (mp[nd * 10 + 9] != qq[2] || (mp[nd * 10 + 9] = qq[3]) >= 0) && (lz[nd] = true) ? 0 : 0
                                : (!lz[nd] || AM[0].applyAsInt(2 * nd, nd) + AM[0].applyAsInt(2 * nd + 1, nd) == 0
                                        && (mp[nd * 10 + 0] = 0) >= 0 && (mp[nd * 10 + 1] = 1) >= 0 && (mp[nd * 10 + 2] = 2) >= 0 && (mp[nd * 10 + 3] = 3) >= 0 && (mp[nd * 10 + 4] = 4) >= 0 && (mp[nd * 10 + 5] = 5) >= 0 && (mp[nd * 10 + 6] = 6) >= 0 && (mp[nd * 10 + 7] = 7) >= 0 && (mp[nd * 10 + 8] = 8) >= 0 && (mp[nd * 10 + 9] = 9) >= 0 && !(lz[nd] = false))
                                        && F[0].applyAsInt(2 * nd) + F[0].applyAsInt(2 * nd + 1) == 0
                                        && (sum[nd] = sum[2 * nd] + sum[2 * nd + 1]) >= 0
                                        && (cnt[nd * 10 + 0] = cnt[2 * nd * 10 + 0] + cnt[(2 * nd + 1) * 10 + 0]) >= 0 && (cnt[nd * 10 + 1] = cnt[2 * nd * 10 + 1] + cnt[(2 * nd + 1) * 10 + 1]) >= 0 && (cnt[nd * 10 + 2] = cnt[2 * nd * 10 + 2] + cnt[(2 * nd + 1) * 10 + 2]) >= 0 && (cnt[nd * 10 + 3] = cnt[2 * nd * 10 + 3] + cnt[(2 * nd + 1) * 10 + 3]) >= 0 && (cnt[nd * 10 + 4] = cnt[2 * nd * 10 + 4] + cnt[(2 * nd + 1) * 10 + 4]) >= 0 && (cnt[nd * 10 + 5] = cnt[2 * nd * 10 + 5] + cnt[(2 * nd + 1) * 10 + 5]) >= 0 && (cnt[nd * 10 + 6] = cnt[2 * nd * 10 + 6] + cnt[(2 * nd + 1) * 10 + 6]) >= 0 && (cnt[nd * 10 + 7] = cnt[2 * nd * 10 + 7] + cnt[(2 * nd + 1) * 10 + 7]) >= 0 && (cnt[nd * 10 + 8] = cnt[2 * nd * 10 + 8] + cnt[(2 * nd + 1) * 10 + 8]) >= 0 && (cnt[nd * 10 + 9] = cnt[2 * nd * 10 + 9] + cnt[(2 * nd + 1) * 10 + 9]) >= 0 ? 0 : 0) != null
                && (F[1] = nd -> nr[nd] < qq[0] || nl[nd] > qq[1] ? 0
                        : nl[nd] >= qq[0] && nr[nd] <= qq[1] ? (acc[0] += sum[nd]) >= 0 ? 0 : 0
                                : (!lz[nd] || AM[0].applyAsInt(2 * nd, nd) + AM[0].applyAsInt(2 * nd + 1, nd) == 0
                                        && (mp[nd * 10 + 0] = 0) >= 0 && (mp[nd * 10 + 1] = 1) >= 0 && (mp[nd * 10 + 2] = 2) >= 0 && (mp[nd * 10 + 3] = 3) >= 0 && (mp[nd * 10 + 4] = 4) >= 0 && (mp[nd * 10 + 5] = 5) >= 0 && (mp[nd * 10 + 6] = 6) >= 0 && (mp[nd * 10 + 7] = 7) >= 0 && (mp[nd * 10 + 8] = 8) >= 0 && (mp[nd * 10 + 9] = 9) >= 0 && !(lz[nd] = false))
                                        && F[1].applyAsInt(2 * nd) + F[1].applyAsInt(2 * nd + 1) == 0 ? 0 : 0) != null
                && new int[]{2 + n} instanceof int[] p
                ? IntStream.range(0, q).mapToObj(qi -> (Integer) o[p[0]++] instanceof Integer tp && (qq[0] = o[p[0]++] - 1) >= 0 && (qq[1] = o[p[0]++] - 1) >= 0
                        && (tp == 1 ? (qq[2] = o[p[0]++]) >= 0 && (qq[3] = o[p[0]++]) >= 0 && (qq[2] == qq[3] || F[0].applyAsInt(1) == 0) : (acc[0] = 0) == 0 && F[1].applyAsInt(1) == 0)
                        ? (tp == 2 ? acc[0] + "\n" : "") : "").collect(Collectors.joining()) : "");
    }
}
