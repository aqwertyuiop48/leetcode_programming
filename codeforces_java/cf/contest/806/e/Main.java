import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) (1 << 20) instanceof Integer N && (Integer) 500000 instanceof Integer OFF
                && new int[2 * N] instanceof int[] sm && new int[2 * N] instanceof int[] mn && new int[N] instanceof int[] c
                && IntStream.range(0, N).allMatch(i -> (sm[N + i] = mn[N + i] = 1) > 0)
                && IntStream.range(1, N).allMatch(z -> (Integer) (N - z) instanceof Integer i && (sm[i] = sm[2 * i] + sm[2 * i + 1]) > 0 && (mn[i] = Math.min(mn[2 * i], sm[2 * i] + mn[2 * i + 1])) > -1000000000)
                && new int[4] instanceof int[] u
                && ((IntPredicate) (I -> (u[0] = 1) == 1 && (u[1] = 0) == 0 && (u[2] = Integer.MAX_VALUE) > 0
                        && IntStream.range(0, 20).allMatch(s -> ((I >> (19 - s)) & 1) == 0
                                ? (u[2] = Math.min(u[2], u[1] + sm[2 * u[0]] + mn[2 * u[0] + 1])) > -1000000000 && (u[0] = 2 * u[0]) > 0
                                : (u[1] += sm[2 * u[0]]) > -1000000000 && (u[0] = 2 * u[0] + 1) > 0)
                        && (u[2] = Math.min(u[2], u[1] + mn[u[0]])) > -1000000000)) instanceof IntPredicate desc
                && new int[]{0} instanceof int[] pv && new StringBuilder() instanceof StringBuilder sb
                && IntStream.rangeClosed(1, n).allMatch(k -> (Integer) (o[k] + OFF) instanceof Integer x
                        && (sm[N + x] = mn[N + x] = 1 - ++c[x]) > -1000000000
                        && IntStream.range(1, 21).allMatch(s -> (Integer) ((N + x) >> s) instanceof Integer i && (sm[i] = sm[2 * i] + sm[2 * i + 1]) > -1000000000 && (mn[i] = Math.min(mn[2 * i], sm[2 * i] + mn[2 * i + 1])) > -1000000000)
                        && desc.test(OFF - pv[0])
                        && (OFF - pv[0] - u[1] <= pv[0] || ++pv[0] > 0 && desc.test(OFF - pv[0]))
                        && sb.append(k + Math.min(-2 * pv[0], u[2] - OFF - 1)).append('\n') != null)
                ? sb.toString() : "");
    }
}
