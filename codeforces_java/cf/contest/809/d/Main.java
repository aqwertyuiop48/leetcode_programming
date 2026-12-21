
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[(n / 2048 + 4) * 4096] instanceof int[] arr && new int[n + 2] instanceof int[] tmp
                && new int[n / 2048 + 4] instanceof int[] sz && new int[n / 2048 + 4] instanceof int[] st && new int[16] instanceof int[] s && (s[1] = 1) > 0
                && ((IntUnaryOperator) (j -> arr[j * 4096 + sz[j] - 1] + st[j] + sz[j] - 1)) instanceof IntUnaryOperator lastA
                && ((IntPredicate) (v -> s[0] == 0 || lastA.applyAsInt(s[1] - 1) < v ? (s[2] = s[1] - 1) >= 0 && (s[3] = sz[s[2]]) >= 0 && (s[4] = s[0]) >= 0
                        : (s[5] = 0) == 0 && (s[6] = s[1]) > 0
                                && IntStream.range(0, 32).anyMatch(z -> s[5] >= s[6] || (((s[7] = (s[5] + s[6]) >>> 1) >= 0 && lastA.applyAsInt(s[7]) >= v) ? (s[6] = s[7]) < 0 : (s[5] = s[7] + 1) < 0))
                                && (s[5] == s[1] ? (s[2] = s[1] - 1) >= 0 && (s[3] = sz[s[2]]) >= 0 && (s[4] = s[0]) >= 0
                                        : (s[2] = s[5]) >= 0 && (s[5] = 0) == 0 && (s[6] = sz[s[2]] - 1) >= 0
                                                && IntStream.range(0, 32).anyMatch(z -> s[5] >= s[6] || (((s[7] = (s[5] + s[6]) >>> 1) >= 0 && arr[s[2] * 4096 + s[7]] + st[s[2]] + s[7] >= v) ? (s[6] = s[7]) < 0 : (s[5] = s[7] + 1) < 0))
                                                && (s[3] = s[5]) >= 0 && (s[4] = st[s[2]] + s[5]) >= 0))) instanceof IntPredicate loc
                && ((IntPredicate) (x -> IntStream.range(0, s[1]).peek(j -> System.arraycopy(arr, j * 4096, tmp, st[j], sz[j])).sum() >= 0 && (s[8] = (s[0] + 2047) / 2048) > 0
                        && IntStream.range(0, s[8]).peek(j -> System.arraycopy(tmp, j * 2048, arr, j * 4096, Math.min(2048, s[0] - j * 2048))).sum() >= 0
                        && IntStream.range(0, s[8]).filter(j -> (sz[j] = Math.min(2048, s[0] - j * 2048)) > 0 && (st[j] = j * 2048) >= 0).count() >= 0 && (s[1] = s[8]) > 0)) instanceof IntPredicate rb
                && IntStream.rangeClosed(1, n).allMatch(i -> loc.test(o[2 * i - 1]) && (s[9] = s[2]) >= 0 && (s[10] = s[3]) >= 0 && (s[11] = s[4]) >= 0
                        && loc.test(o[2 * i]) && (s[12] = s[4] < s[0] ? 1 : 0) >= 0
                        && (s[12] == 0 || IntStream.of(0).peek(z -> System.arraycopy(arr, s[2] * 4096 + s[3] + 1, arr, s[2] * 4096 + s[3], sz[s[2]] - s[3] - 1)).sum() >= 0 && sz[s[2]]-- > 0)
                        && IntStream.range(s[9] + 1, s[12] == 1 ? s[2] + 1 : s[1]).filter(j -> ++st[j] > 0).count() >= 0
                        && IntStream.of(0).peek(z -> System.arraycopy(arr, s[9] * 4096 + s[10], arr, s[9] * 4096 + s[10] + 1, sz[s[9]] - s[10])).sum() >= 0
                        && (arr[s[9] * 4096 + s[10]] = o[2 * i - 1] - s[11]) * 0 == 0 && sz[s[9]]++ >= 0 && (s[12] == 1 || s[0]++ >= 0)
                        && (sz[s[9]] < 4095 && (s[12] == 0 || sz[s[2]] > 0) || rb.test(0)))
                ? s[0] : "");
    }
}
