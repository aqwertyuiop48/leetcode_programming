import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[2] instanceof int[] ps && new int[1] instanceof int[] v
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((v[0] = v[0] * 10 + x - 48) | (ps[1] = 1)) < 0 : ps[1] == 1 && ((o[ps[0]++] = v[0]) | (v[0] = 0) | (ps[1] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) (4 * m) instanceof Integer S
                && new int[n + 3] instanceof int[] st && new int[2 * m] instanceof int[] lst && new int[S + 1] instanceof int[] d && new long[S + 8] instanceof long[] hp
                && new int[]{0, 0, 0} instanceof int[] hs && new long[2] instanceof long[] L && new int[10] instanceof int[] cs && new int[]{-1} instanceof int[] ans
                && IntStream.range(0, 2 * m).allMatch(f -> st[((f & 1) == 0 ? o[2 + 4 * (f >> 1)] : o[3 + 4 * (f >> 1)]) + 1]++ >= 0)
                && IntStream.rangeClosed(1, n).allMatch(x -> (st[x + 1] += st[x]) >= 0)
                && st.clone() instanceof int[] pos
                && IntStream.range(0, 2 * m).mapToLong(f -> ((long) o[4 + 4 * (f >> 1)] << 20) | f).sorted().allMatch(key -> (lst[pos[((key & 1048575) & 1) == 0 ? o[2 + 4 * (int) ((key & 1048575) >> 1)] : o[3 + 4 * (int) ((key & 1048575) >> 1)]]++] = (int) (key & 1048575)) >= 0)
                && new int[2 * n + 6] instanceof int[] ptr && IntStream.rangeClosed(1, n).allMatch(x -> (ptr[2 * x] = st[x]) >= 0 && (ptr[2 * x + 1] = st[x]) >= 0)
                && ((LongPredicate) key -> (cs[8] = hs[0]++) >= 0
                        && (IntStream.range(0, 25).anyMatch(z -> !(cs[8] > 0 && hp[(cs[8] - 1) >> 1] > key && (hp[cs[8]] = hp[(cs[8] - 1) >> 1]) >= 0 && (cs[8] = (cs[8] - 1) >> 1) >= 0)) || true)
                        && (hp[cs[8]] = key) >= 0) instanceof LongPredicate push
                && ((IntSupplier) () -> (L[0] = hp[0]) >= 0 && hs[0]-- > 0 && (L[1] = hp[hs[0]]) >= 0 && (cs[8] = 0) == 0
                        && (IntStream.range(0, 25).anyMatch(z -> !((cs[9] = 2 * cs[8] + 1) < hs[0] && ((cs[9] + 1 < hs[0] && hp[cs[9] + 1] < hp[cs[9]]) ? ++cs[9] > 0 : true) && hp[cs[9]] < L[1]
                                && (hp[cs[8]] = hp[cs[9]]) >= 0 && (cs[8] = cs[9]) > 0)) || true)
                        && (hp[cs[8]] = L[1]) >= 0 ? 1 : 0) instanceof IntSupplier pop
                && push.test(S)
                && (IntStream.range(0, S + 4).anyMatch(z -> hs[0] == 0 || pop.getAsInt() > 0 && (cs[0] = (int) (L[0] >> 22)) >= 0 && (cs[1] = (int) (L[0] & 4194303)) >= 0 && d[cs[1]] == cs[0]
                        && ((cs[1] == S ? (cs[2] = 1) > 0 && (cs[3] = 0) == 0
                                : (cs[2] = (cs[1] & 2) == 0 ? o[3 + 4 * (cs[1] >> 2)] : o[2 + 4 * (cs[1] >> 2)]) > 0 && (cs[3] = ((o[5 + 4 * (cs[1] >> 2)] - cs[0]) & 1) == 0 ? o[5 + 4 * (cs[1] >> 2)] : o[5 + 4 * (cs[1] >> 2)] - 1) >= 0)
                                && (cs[2] == n ? (ans[0] = cs[0]) >= 0
                                        : (cs[4] = 2 * cs[2] + (cs[0] & 1)) > 0
                                                && (IntStream.range(0, st[cs[2] + 1] - ptr[cs[4]]).anyMatch(zz -> !(o[4 + 4 * (lst[ptr[cs[4]]] >> 1)] <= cs[3] && (cs[5] = lst[ptr[cs[4]]++]) >= 0
                                                        && (cs[6] = Math.max(cs[0], o[4 + 4 * (cs[5] >> 1)])) >= 0 && (cs[6] += (cs[6] - cs[0]) & 1) >= 0
                                                        && (cs[6] > cs[3] || cs[6] + 1 > o[5 + 4 * (cs[5] >> 1)] || (cs[7] = cs[5] * 2 + ((cs[6] + 1) & 1)) < 0 || (d[cs[7]] != 0 && d[cs[7]] <= cs[6] + 1)
                                                                || (d[cs[7]] = cs[6] + 1) > 0 && push.test(((long) (cs[6] + 1) << 22) | cs[7]))))
                                                        && false)))) || true)
                ? ans[0] : "");
    }
}
