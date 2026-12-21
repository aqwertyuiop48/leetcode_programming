
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
                && (Integer) Integer.parseInt(tk[0]) instanceof Integer n && (Long) (Long.parseLong(tk[1]) >> 1) instanceof Long a && (Long) Long.parseLong(tk[2]) instanceof Long p
                && (Integer) Math.max(2, Integer.highestOneBit(2 * n + 1) * 2) instanceof Integer sz && (Integer) Integer.numberOfTrailingZeros(sz) instanceof Integer LG
                && (Integer) Math.max(1, (int) Math.sqrt((double) p)) instanceof Integer cut
                && new double[sz] instanceof double[] rtR && new double[sz] instanceof double[] rtI && (rtR[1] = 1) > 0
                && IntStream.range(2, sz).allMatch(i -> (Integer) Integer.highestOneBit(i) instanceof Integer k
                        && (rtR[i] = Math.cos(Math.PI * (i - k) / k)) > -2 && (rtI[i] = Math.sin(Math.PI * (i - k) / k)) > -2)
                && new int[sz] instanceof int[] rev && IntStream.range(1, sz).allMatch(i -> (rev[i] = (rev[i / 2] | (i & 1) << LG) / 2) >= 0)
                && new double[12][sz] instanceof double[][] AR && new double[24] instanceof double[] tw && new int[5] instanceof int[] ui && new int[3] instanceof int[] cs
                && ((IntPredicate) (t -> AR[2 * t] instanceof double[] re && AR[2 * t + 1] instanceof double[] im
                        && IntStream.range(0, cs[1]).allMatch(lv -> (Integer) (1 << lv) instanceof Integer ln && IntStream.range(0, cs[0] / 2).map(x -> ((ui[0] = ((x >> lv) << (lv + 1)) | (x & (ln - 1))) >= 0
                                && (ui[1] = (x & (ln - 1)) + ln) > 0 && (ui[2] = ui[0] + ln) > 0
                                && (tw[0] = rtR[ui[1]] * re[ui[2]] - rtI[ui[1]] * im[ui[2]]) > -1e300
                                && (tw[1] = rtR[ui[1]] * im[ui[2]] + rtI[ui[1]] * re[ui[2]]) > -1e300
                                && (re[ui[2]] = re[ui[0]] - tw[0]) > -1e300 && (im[ui[2]] = im[ui[0]] - tw[1]) > -1e300
                                && (re[ui[0]] += tw[0]) > -1e300 && (im[ui[0]] += tw[1]) > -1e300) ? 0 : 1).sum() == 0))) instanceof IntPredicate fft
                && ((IntPredicate) (t -> AR[2 * t] instanceof double[] re && AR[2 * t + 1] instanceof double[] im
                        && IntStream.range(0, cs[1]).allMatch(lvq -> (Integer) (cs[1] - 1 - lvq) instanceof Integer lv && (Integer) (1 << lv) instanceof Integer ln && IntStream.range(0, cs[0] / 2).map(x -> ((ui[0] = ((x >> lv) << (lv + 1)) | (x & (ln - 1))) >= 0
                                && (ui[1] = (x & (ln - 1)) + ln) > 0 && (ui[2] = ui[0] + ln) > 0
                                && (tw[0] = re[ui[0]] - re[ui[2]]) > -1e300 && (tw[1] = im[ui[0]] - im[ui[2]]) > -1e300
                                && (re[ui[0]] += re[ui[2]]) > -1e300 && (im[ui[0]] += im[ui[2]]) > -1e300
                                && (re[ui[2]] = rtR[ui[1]] * tw[0] - rtI[ui[1]] * tw[1]) > -1e300 && (im[ui[2]] = rtR[ui[1]] * tw[1] + rtI[ui[1]] * tw[0]) > -1e300) ? 0 : 1).sum() == 0))) instanceof IntPredicate dif
                && ((IntPredicate) (t -> (tw[4 * t] = (AR[2 * t][ui[4]] + AR[2 * t][ui[3]]) / 2) > -1e300 && (tw[4 * t + 1] = (AR[2 * t + 1][ui[4]] - AR[2 * t + 1][ui[3]]) / 2) > -1e300
                        && (tw[4 * t + 2] = (AR[2 * t + 1][ui[4]] + AR[2 * t + 1][ui[3]]) / 2) > -1e300 && (tw[4 * t + 3] = -(AR[2 * t][ui[4]] - AR[2 * t][ui[3]]) / 2) > -1e300)) instanceof IntPredicate ex
                && ((IntPredicate) (zz -> IntStream.range(0, cs[0]).allMatch(i -> (ui[3] = (rev[(cs[0] - (rev[i] >> (LG - cs[1]))) & (cs[0] - 1)] >> (LG - cs[1]))) >= 0 && (ui[4] = i) >= 0
                        && ex.test(0) && ex.test(1) && ex.test(2)
                        && (tw[12] = tw[8] * tw[0] - tw[9] * tw[1]) > -1e300 && (tw[13] = tw[8] * tw[1] + tw[9] * tw[0]) > -1e300 && (tw[14] = tw[8] * tw[2] - tw[9] * tw[3] + tw[10] * tw[0] - tw[11] * tw[1]) > -1e300 && (tw[15] = tw[8] * tw[3] + tw[9] * tw[2] + tw[10] * tw[1] + tw[11] * tw[0]) > -1e300 && (tw[16] = tw[10] * tw[2] - tw[11] * tw[3]) > -1e300 && (tw[17] = tw[10] * tw[3] + tw[11] * tw[2]) > -1e300
                        && (tw[18] = tw[8] * tw[4] - tw[9] * tw[5]) > -1e300 && (tw[19] = tw[8] * tw[5] + tw[9] * tw[4]) > -1e300 && (tw[20] = tw[8] * tw[6] - tw[9] * tw[7] + tw[10] * tw[4] - tw[11] * tw[5]) > -1e300 && (tw[21] = tw[8] * tw[7] + tw[9] * tw[6] + tw[10] * tw[5] + tw[11] * tw[4]) > -1e300 && (tw[22] = tw[10] * tw[6] - tw[11] * tw[7]) > -1e300 && (tw[23] = tw[10] * tw[7] + tw[11] * tw[6]) > -1e300
                        && (AR[6][i] = tw[12] - tw[15]) > -1e300 && (AR[7][i] = tw[13] + tw[14]) > -1e300
                        && (AR[8][i] = tw[16] - tw[19]) > -1e300 && (AR[9][i] = tw[17] + tw[18]) > -1e300
                        && (AR[10][i] = tw[20] - tw[23]) > -1e300 && (AR[11][i] = tw[21] + tw[22]) > -1e300))) instanceof IntPredicate spec
                && new int[2][] instanceof int[][] CV && new int[n + 1] instanceof int[] s && new int[n + 1] instanceof int[] f && new int[n + 1] instanceof int[] g
                && ((IntPredicate) (zz -> IntStream.range(0, cs[0]).allMatch(i -> (AR[0][i] = i <= cs[2] ? f[i] / cut : 0) > -1 && (AR[1][i] = i <= cs[2] ? f[i] % cut : 0) > -1
                                && (AR[2][i] = i <= cs[2] ? g[i] / cut : 0) > -1 && (AR[3][i] = i <= cs[2] ? g[i] % cut : 0) > -1
                                && (AR[4][i] = i <= cs[2] ? s[i] / cut : 0) > -1 && (AR[5][i] = i <= cs[2] ? s[i] % cut : 0) > -1)
                        && dif.test(0) && dif.test(1) && dif.test(2) && spec.test(0) && fft.test(3) && fft.test(4) && fft.test(5)
                        && IntStream.rangeClosed(0, n).allMatch(i -> (ui[3] = (cs[0] - i) & (cs[0] - 1)) >= 0
                                && (CV[0][i] = i >= cs[0] ? 0 : (int) (((Math.floorMod(Math.round(AR[6][ui[3]] / cs[0]), p) * cut + Math.floorMod(Math.round(AR[7][ui[3]] / cs[0]), p)) % p * cut + Math.floorMod(Math.round(AR[8][ui[3]] / cs[0]), p)) % p)) >= 0
                                && (CV[1][i] = i >= cs[0] ? 0 : (int) (((Math.floorMod(Math.round(AR[9][ui[3]] / cs[0]), p) * cut + Math.floorMod(Math.round(AR[10][ui[3]] / cs[0]), p)) % p * cut + Math.floorMod(Math.round(AR[11][ui[3]] / cs[0]), p)) % p)) >= 0))) instanceof IntPredicate conv
                && new int[n + 1] instanceof int[] tf && new int[n + 1] instanceof int[] tg && new long[3] instanceof long[] st
                && (f[0] = (int) (1 % p)) >= 0 && (st[0] = a == 0 ? 0 : Long.highestOneBit(a)) >= 0
                && IntStream.range(0, 64).allMatch(it -> st[0] == 0
                        || IntStream.rangeClosed(0, n).allMatch(i -> (s[i] = (int) ((f[i] + (long) g[i]) % p)) >= 0)
                        && (f[0] = 0) == 0
                        && (CV[0] = st[1] != 0 ? tg : tf) != null && (CV[1] = st[1] != 0 ? tf : tg) != null && (cs[0] = Math.max(2, Integer.highestOneBit(2 * cs[2] + 1) * 2)) > 0 && (cs[1] = Integer.numberOfTrailingZeros(cs[0])) >= 0 && conv.test(0) && (cs[2] = Math.min(n, 2 * cs[2] + 1)) >= 0 && (f[0] = (int) (1 % p)) >= 0 && true
                        && (f[0] = (int) (1 % p)) >= 0
                        && IntStream.rangeClosed(0, n).allMatch(i -> (f[i] = (int) ((f[i] + (long) tf[i]) % p)) >= 0 && (g[i] = (int) ((g[i] + (long) tg[i]) % p)) >= 0)
                        && ((st[1] = st[0] & a) == 0 || IntStream.range(0, n).allMatch(t -> (f[n - t] = (int) ((f[n - t] + (long) f[n - t - 1] + g[n - t - 1]) % p)) >= 0))
                        && IntStream.iterate(1, i -> i <= n, i -> i + 2).allMatch(i -> (st[2] = (st[2] + f[i]) % p) >= 0)
                        && (st[0] >>= 1) >= 0)
                ? st[2] + "\n" : "");
    }
}
