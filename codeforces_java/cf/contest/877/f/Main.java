import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2 * n + 2] instanceof Integer q && new long[n + 1] instanceof long[] p
                && IntStream.rangeClosed(1, n).allMatch(i -> (p[i] = p[i - 1] + (o[1 + i] == 1 ? 1L : -1L) * o[n + 1 + i]) > Long.MIN_VALUE)
                && Arrays.stream(p).sorted().distinct().toArray() instanceof long[] vs && (Integer) vs.length instanceof Integer D
                && new int[n + 1] instanceof int[] id && new int[n + 1] instanceof int[] idP && new int[n + 1] instanceof int[] idM && new int[D + 1] instanceof int[] cnt
                && IntStream.rangeClosed(0, n).allMatch(i -> (id[i] = Arrays.binarySearch(vs, p[i])) >= 0 && (idP[i] = Arrays.binarySearch(vs, p[i] + k)) > -2000000000 && (idM[i] = Arrays.binarySearch(vs, p[i] - k)) > -2000000000 && (idP[i] = idP[i] < 0 ? D : idP[i]) >= 0 && (idM[i] = idM[i] < 0 ? D : idM[i]) >= 0)
                && (Integer) Math.max(1, (int) ((n + 1) / Math.sqrt(q))) instanceof Integer B
                && IntStream.range(0, q).mapToLong(j -> ((long) ((o[2 * n + 3 + 2 * j] - 1) / B) << 40) | ((long) (((o[2 * n + 3 + 2 * j] - 1) / B) % 2 == 1 ? n + 1 - o[2 * n + 4 + 2 * j] : o[2 * n + 4 + 2 * j]) << 20) | j).sorted().toArray() instanceof long[] keys
                && new long[3] instanceof long[] st && new long[q] instanceof long[] ans && (st[1] = -1) < 0
                && Arrays.stream(keys).allMatch(key -> (Integer) (int) (key & 0xFFFFF) instanceof Integer j && (Integer) (o[2 * n + 3 + 2 * j] - 1) instanceof Integer L && (Integer) o[2 * n + 4 + 2 * j] instanceof Integer R && (Integer) (int) st[0] instanceof Integer cl0 && (Integer) (int) st[1] instanceof Integer cr0
                        && IntStream.range(0, Math.max(0, cl0 - L)).filter(z -> (st[2] += cnt[idP[cl0 - 1 - z]] + 0 * (cnt[id[cl0 - 1 - z]]++)) == Long.MIN_VALUE).count() == 0
                        && IntStream.range(0, Math.max(0, R - cr0)).filter(z -> (st[2] += cnt[idM[cr0 + 1 + z]] + 0 * (cnt[id[cr0 + 1 + z]]++)) == Long.MIN_VALUE).count() == 0
                        && (Integer) Math.min(cl0, L) instanceof Integer cl1 && (Integer) Math.max(cr0, R) instanceof Integer cr1
                        && IntStream.range(0, Math.max(0, L - cl1)).filter(z -> (st[2] -= 0 * (cnt[id[cl1 + z]]--) + cnt[idP[cl1 + z]]) == Long.MIN_VALUE).count() == 0
                        && IntStream.range(0, Math.max(0, cr1 - R)).filter(z -> (st[2] -= 0 * (cnt[id[cr1 - z]]--) + cnt[idM[cr1 - z]]) == Long.MIN_VALUE).count() == 0
                        && (st[0] = Math.max(cl1, L)) >= 0 && (st[1] = Math.min(cr1, R)) >= 0 && (ans[j] = st[2]) >= 0)
                ? Arrays.stream(ans).mapToObj(Long::toString).collect(Collectors.joining("\n")) : "");
    }
}
