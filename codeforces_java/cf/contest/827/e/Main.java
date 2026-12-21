
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] ts && new int[raw.length / 2 + 8] instanceof int[] te && new int[2] instanceof int[] pc
                && IntStream.rangeClosed(0, raw.length).allMatch(i -> ((i < raw.length && raw[i] > 32) ? (i == 0 || raw[i - 1] <= 32) && (ts[pc[0]] = i) >= 0 : i > 0 && raw[i - 1] > 32 && (te[pc[0]++] = i) >= 0) || true)
                && ((IntUnaryOperator) (k -> IntStream.range(ts[k], te[k]).reduce(0, (a, i) -> a * 10 + raw[i] - 48))) instanceof IntUnaryOperator num
                && new StringBuilder() instanceof StringBuilder sb && new double[4] instanceof double[] d
                && IntStream.range(0, num.applyAsInt(0)).allMatch(tc -> (Integer) num.applyAsInt(1 + 2 * tc) instanceof Integer n && (Integer) ts[2 + 2 * tc] instanceof Integer s0
                        && (Integer) (Integer.highestOneBit(2 * n) * 2) instanceof Integer N && (Integer) (Integer.numberOfTrailingZeros(N)) instanceof Integer LGN
                        && new double[N] instanceof double[] re && new double[N] instanceof double[] im
                        && IntStream.range(0, n).allMatch(i -> (re[i] = raw[s0 + i] == 'V' ? 1 : 0) >= 0 && (im[n - 1 - i] = raw[s0 + i] == 'K' ? 1 : 0) >= 0)
                        && new double[N] instanceof double[] rtR && new double[N] instanceof double[] rtI && (rtR[1] = 1) > 0
                        && IntStream.range(2, N).allMatch(i -> (Integer) Integer.highestOneBit(i) instanceof Integer k
                                && (rtR[i] = Math.cos(Math.PI * (i - k) / k)) > -2 && (rtI[i] = Math.sin(Math.PI * (i - k) / k)) > -2)
                        && new int[3] instanceof int[] ui && new double[2] instanceof double[] tw
                        && IntStream.range(0, LGN).allMatch(lvq -> (Integer) (LGN - 1 - lvq) instanceof Integer lv && (Integer) (1 << lv) instanceof Integer ln && IntStream.range(0, N / 2).map(x -> ((ui[0] = ((x >> lv) << (lv + 1)) | (x & (ln - 1))) >= 0
                                && (ui[1] = (x & (ln - 1)) + ln) > 0 && (ui[2] = ui[0] + ln) > 0
                                && (tw[0] = re[ui[0]] - re[ui[2]]) > -1e300 && (tw[1] = im[ui[0]] - im[ui[2]]) > -1e300
                                && (re[ui[0]] += re[ui[2]]) > -1e300 && (im[ui[0]] += im[ui[2]]) > -1e300
                                && (re[ui[2]] = rtR[ui[1]] * tw[0] - rtI[ui[1]] * tw[1]) > -1e300 && (im[ui[2]] = rtR[ui[1]] * tw[1] + rtI[ui[1]] * tw[0]) > -1e300) ? 0 : 1).sum() == 0)
                        && IntStream.range(0, N).allMatch(i -> (d[2] = re[i] * re[i] - im[i] * im[i]) == d[2] && (im[i] = 2 * re[i] * im[i]) == im[i] && (re[i] = d[2]) == d[2])
                        && IntStream.range(0, LGN).allMatch(lv -> (Integer) (1 << lv) instanceof Integer ln && IntStream.range(0, N / 2).map(x -> ((ui[0] = ((x >> lv) << (lv + 1)) | (x & (ln - 1))) >= 0
                                && (ui[1] = (x & (ln - 1)) + ln) > 0 && (ui[2] = ui[0] + ln) > 0
                                && (tw[0] = rtR[ui[1]] * re[ui[2]] - rtI[ui[1]] * im[ui[2]]) > -1e300
                                && (tw[1] = rtR[ui[1]] * im[ui[2]] + rtI[ui[1]] * re[ui[2]]) > -1e300
                                && (re[ui[2]] = re[ui[0]] - tw[0]) > -1e300 && (im[ui[2]] = im[ui[0]] - tw[1]) > -1e300
                                && (re[ui[0]] += tw[0]) > -1e300 && (im[ui[0]] += tw[1]) > -1e300) ? 0 : 1).sum() == 0)
                        && new boolean[n + 1] instanceof boolean[] bad
                        && IntStream.range(1, n).allMatch(x -> (bad[x] = im[(N - n + 1 - x) & (N - 1)] / N / 2 > 0.5 || im[(N - n + 1 + x) & (N - 1)] / N / 2 > 0.5) || true)
                        && new StringBuilder() instanceof StringBuilder lst && new int[1] instanceof int[] cn
                        && IntStream.rangeClosed(1, n).filter(x -> IntStream.range(1, (n - 1) / x + 1).noneMatch(k -> bad[k * x])).allMatch(x -> ++cn[0] > 0 && lst.append(x).append(' ') != null)
                        && sb.append(cn[0]).append('\n').append(lst).append('\n') != null)
                ? sb.toString() : "");
    }
}
