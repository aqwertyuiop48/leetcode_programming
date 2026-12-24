import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer a && (Integer) o[2] instanceof Integer b && (Integer) o[3] instanceof Integer c && (Integer) o[4] instanceof Integer d
                && (Integer) o[5] instanceof Integer st && (Integer) o[6] instanceof Integer len
                && IntStream.range(0, n).mapToLong(i -> o[7 + 2 * i]).toArray() instanceof long[] t
                && new long[n + 1] instanceof long[] P && new long[n + 1] instanceof long[] W && new long[20][] instanceof long[][] sp
                && IntStream.range(0, n).mapToLong(i -> (P[i + 1] = P[i] + (o[8 + 2 * i] == 1 ? a : -b)) * 0 + (W[i + 1] = W[i] + (o[8 + 2 * i] == 1 ? c : -d)) * 0).sum() == 0
                && (sp[0] = W) instanceof long[]
                && IntStream.range(1, 20).filter(j -> (1 << j) <= n + 1).mapToLong(j -> (sp[j] = new long[n + 1]) == null ? 0 : IntStream.rangeClosed(0, n + 1 - (1 << j)).mapToLong(i -> sp[j][i] = Math.min(sp[j - 1][i], sp[j - 1][i + (1 << (j - 1))])).sum()).sum() * 0 == 0
                && (Integer) IntStream.range(0, n).filter(i -> st + P[i + 1] < 0).findFirst().orElse(n) instanceof Integer lim
                && IntStream.rangeClosed(0, lim).filter(cc -> (Long) (cc == 0 ? 0L : t[cc - 1] + 1) instanceof Long T
                        && (Integer) Arrays.binarySearch(t, 0, n, T + len - 1) instanceof Integer r && (Integer) (r >= 0 ? r + 1 : -r - 1) instanceof Integer m
                        && (m == cc || (Integer) (31 - Integer.numberOfLeadingZeros(m - cc)) instanceof Integer k
                                && Math.min(sp[k][cc + 1], sp[k][m - (1 << k) + 1]) - W[cc] + st + P[cc] >= 0)).findFirst() instanceof OptionalInt res
                ? (Object) (res.isEmpty() ? -1L : (res.getAsInt() == 0 ? 0L : t[res.getAsInt() - 1] + 1)) : "");
    }
}
