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
                        && new int[N] instanceof int[] rev && IntStream.range(1, N).allMatch(i -> (rev[i] = (rev[i >> 1] >> 1) | ((i & 1) << (LGN - 1))) >= 0)
                        && new double[N / 2] instanceof double[] ct && new double[N / 2] instanceof double[] stt
                        && IntStream.range(0, N / 2).allMatch(k -> (ct[k] = Math.cos(2 * Math.PI * k / N)) <= 1 && (stt[k] = Math.sin(2 * Math.PI * k / N)) <= 1)
                        && ((DoubleUnaryOperator) (sg -> IntStream.range(0, N).allMatch(i -> rev[i] <= i || (d[0] = re[i]) == d[0] && (re[i] = re[rev[i]]) == re[i] && (re[rev[i]] = d[0]) == d[0] && (d[0] = im[i]) == d[0] && (im[i] = im[rev[i]]) == im[i] && (im[rev[i]] = d[0]) == d[0])
                                && IntStream.range(0, LGN).allMatch(sgi -> (Integer) (1 << sgi) instanceof Integer len
                                        && IntStream.range(0, N / 2).allMatch(b -> (d[0] = ct[((b & (len - 1)) << (LGN - 1 - sgi))] * re[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len] - sg * stt[((b & (len - 1)) << (LGN - 1 - sgi))] * im[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len]) == d[0]
                                                && (d[1] = ct[((b & (len - 1)) << (LGN - 1 - sgi))] * im[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len] + sg * stt[((b & (len - 1)) << (LGN - 1 - sgi))] * re[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len]) == d[1]
                                                && (re[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len] = re[((b - (b & (len - 1))) << 1) + (b & (len - 1))] - d[0]) == re[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len]
                                                && (im[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len] = im[((b - (b & (len - 1))) << 1) + (b & (len - 1))] - d[1]) == im[(((b - (b & (len - 1))) << 1) + (b & (len - 1))) + len]
                                                && (re[((b - (b & (len - 1))) << 1) + (b & (len - 1))] += d[0]) == re[((b - (b & (len - 1))) << 1) + (b & (len - 1))] && (im[((b - (b & (len - 1))) << 1) + (b & (len - 1))] += d[1]) == im[((b - (b & (len - 1))) << 1) + (b & (len - 1))]))
                                ? 0 : 1)) instanceof DoubleUnaryOperator fft
                        && fft.applyAsDouble(1) == 0
                        && IntStream.range(0, N).allMatch(i -> (d[2] = re[i] * re[i] - im[i] * im[i]) == d[2] && (im[i] = 2 * re[i] * im[i]) == im[i] && (re[i] = d[2]) == d[2])
                        && fft.applyAsDouble(-1) == 0
                        && new boolean[n + 1] instanceof boolean[] bad
                        && IntStream.range(1, n).allMatch(x -> (bad[x] = im[n - 1 + x] / N / 2 > 0.5 || im[n - 1 - x] / N / 2 > 0.5) || true)
                        && new StringBuilder() instanceof StringBuilder lst && new int[1] instanceof int[] cn
                        && IntStream.rangeClosed(1, n).filter(x -> IntStream.range(1, (n - 1) / x + 1).noneMatch(k -> bad[k * x])).allMatch(x -> ++cn[0] > 0 && lst.append(x).append(' ') != null)
                        && sb.append(cn[0]).append('\n').append(lst).append('\n') != null)
                ? sb.toString() : "");
    }
}
