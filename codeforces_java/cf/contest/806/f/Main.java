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
                && new double[8][sz] instanceof double[][] AR && new double[8] instanceof double[] tw && new int[4] instanceof int[] ui
                && ((IntPredicate) (t -> AR[2 * t] instanceof double[] re && AR[2 * t + 1] instanceof double[] im
                        && IntStream.range(0, sz).allMatch(i -> i >= rev[i] || (tw[0] = re[i]) > -1e300 && (re[i] = re[rev[i]]) > -1e300 && (re[rev[i]] = tw[0]) > -1e300
                                && (tw[0] = im[i]) > -1e300 && (im[i] = im[rev[i]]) > -1e300 && (im[rev[i]] = tw[0]) > -1e300)
                        && IntStream.range(0, LG).allMatch(lv -> IntStream.range(0, sz / 2).allMatch(x -> (ui[0] = ((x >> lv) << (lv + 1)) | (x & ((1 << lv) - 1))) >= 0
                                && (ui[1] = (x & ((1 << lv) - 1)) + (1 << lv)) > 0 && (ui[2] = ui[0] + (1 << lv)) > 0
                                && (tw[0] = rtR[ui[1]] * re[ui[2]] - rtI[ui[1]] * im[ui[2]]) > -1e300
                                && (tw[1] = rtR[ui[1]] * im[ui[2]] + rtI[ui[1]] * re[ui[2]]) > -1e300
                                && (re[ui[2]] = re[ui[0]] - tw[0]) > -1e300 && (im[ui[2]] = im[ui[0]] - tw[1]) > -1e300
                                && (re[ui[0]] += tw[0]) > -1e300 && (im[ui[0]] += tw[1]) > -1e300)))) instanceof IntPredicate fft
                && new int[3][] instanceof int[][] CV
                && ((IntPredicate) (zz -> IntStream.range(0, 4).allMatch(t -> IntStream.range(0, sz).allMatch(i -> (AR[t][i] = 0) == 0))
                        && IntStream.rangeClosed(0, n).allMatch(i -> (AR[0][i] = CV[0][i] / cut) > -1 && (AR[1][i] = CV[0][i] % cut) > -1
                                && (AR[2][i] = CV[1][i] / cut) > -1 && (AR[3][i] = CV[1][i] % cut) > -1)
                        && fft.test(0) && fft.test(1)
                        && IntStream.range(0, sz).allMatch(i -> (ui[3] = -i & (sz - 1)) >= 0
                                && (tw[2] = AR[0][i] + AR[0][ui[3]]) > -1e300 && (tw[3] = AR[1][i] - AR[1][ui[3]]) > -1e300
                                && (tw[4] = AR[0][i] - AR[0][ui[3]]) > -1e300 && (tw[5] = AR[1][i] + AR[1][ui[3]]) > -1e300
                                && (AR[4][ui[3]] = (tw[2] * AR[2][i] - tw[3] * AR[3][i]) / (2.0 * sz)) > -1e300 && (AR[5][ui[3]] = (tw[2] * AR[3][i] + tw[3] * AR[2][i]) / (2.0 * sz)) > -1e300
                                && (AR[6][ui[3]] = (tw[4] * AR[3][i] + tw[5] * AR[2][i]) / (2.0 * sz)) > -1e300 && (AR[7][ui[3]] = -(tw[4] * AR[2][i] - tw[5] * AR[3][i]) / (2.0 * sz)) > -1e300)
                        && fft.test(2) && fft.test(3)
                        && IntStream.rangeClosed(0, n).allMatch(i -> (Long) Math.floorMod(Math.round(AR[4][i]), p) instanceof Long av && (Long) Math.floorMod(Math.round(AR[7][i]), p) instanceof Long cv
                                && (Long) Math.floorMod(Math.round(AR[5][i]) + Math.round(AR[6][i]), p) instanceof Long bv
                                && (CV[2][i] = (int) (((av * cut + bv) % p * cut + cv) % p)) >= 0))) instanceof IntPredicate conv
                && new int[n + 1] instanceof int[] f && new int[n + 1] instanceof int[] g && new int[n + 1] instanceof int[] s
                && new int[n + 1] instanceof int[] tf && new int[n + 1] instanceof int[] tg && new long[3] instanceof long[] st
                && (f[0] = (int) (1 % p)) >= 0 && (st[0] = a == 0 ? 0 : Long.highestOneBit(a)) >= 0
                && IntStream.range(0, 64).allMatch(it -> st[0] == 0
                        || IntStream.rangeClosed(0, n).allMatch(i -> (s[i] = (int) ((f[i] + (long) g[i]) % p)) >= 0)
                        && (f[0] = 0) == 0
                        && (CV[0] = s) != null && (CV[1] = f) != null && (CV[2] = st[1] != 0 ? tg : tf) != null && conv.test(0)
                        && (CV[0] = s) != null && (CV[1] = g) != null && (CV[2] = st[1] != 0 ? tf : tg) != null && conv.test(0)
                        && (f[0] = (int) (1 % p)) >= 0
                        && IntStream.rangeClosed(0, n).allMatch(i -> (f[i] = (int) ((f[i] + (long) tf[i]) % p)) >= 0 && (g[i] = (int) ((g[i] + (long) tg[i]) % p)) >= 0)
                        && ((st[1] = st[0] & a) == 0 || IntStream.range(0, n).allMatch(t -> (f[n - t] = (int) ((f[n - t] + (long) f[n - t - 1] + g[n - t - 1]) % p)) >= 0))
                        && IntStream.iterate(1, i -> i <= n, i -> i + 2).allMatch(i -> (st[2] = (st[2] + f[i]) % p) >= 0)
                        && (st[0] >>= 1) >= 0)
                ? st[2] + "\n" : "");
    }
}
