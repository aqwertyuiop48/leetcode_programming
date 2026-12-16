import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer p && (Integer) o[2] instanceof Integer q && (Integer) o[3] instanceof Integer r
                && ((Function<int[], int[]>) cfg -> new int[cfg[2] + 2] instanceof int[] f
                        && IntStream.range(0, n).allMatch(i -> (f[o[4 + 3 * i + cfg[0]]] = Math.max(f[o[4 + 3 * i + cfg[0]]], o[4 + 3 * i + cfg[1]])) >= 0)
                        && IntStream.rangeClosed(1, cfg[2]).allMatch(k -> (f[cfg[2] - k] = Math.max(f[cfg[2] - k], f[cfg[2] - k + 1])) >= 0) ? f : null) instanceof Function<int[], int[]> build
                && build.apply(new int[]{0, 1, p}) instanceof int[] fab && build.apply(new int[]{0, 2, p}) instanceof int[] fac
                && build.apply(new int[]{1, 0, q}) instanceof int[] fba && build.apply(new int[]{1, 2, q}) instanceof int[] fbc
                && build.apply(new int[]{2, 0, r}) instanceof int[] fca && build.apply(new int[]{2, 1, r}) instanceof int[] fcb
                && new long[p + 1] instanceof long[] PS && IntStream.rangeClosed(1, p).allMatch(x -> (PS[x] = PS[x - 1] + fab[x]) >= 0)
                && new int[q + 3] instanceof int[] cnt && IntStream.rangeClosed(1, p).allMatch(x -> ++cnt[fab[x] + 1] > 0)
                && IntStream.rangeClosed(0, q + 1).allMatch(k -> (cnt[q + 1 - k] += cnt[q + 2 - k]) >= 0)
                ? (Long) ((long) p * q * r - ((long) r * PS[p] + (long) q * IntStream.rangeClosed(1, p).mapToLong(x -> fac[x]).sum() + (long) p * IntStream.rangeClosed(1, q).mapToLong(y -> fbc[y]).sum()
                        - IntStream.rangeClosed(1, p).mapToLong(x -> (long) fab[x] * fac[x]).sum() - IntStream.rangeClosed(1, q).mapToLong(y -> (long) fba[y] * fbc[y]).sum() - IntStream.rangeClosed(1, r).mapToLong(z -> (long) fca[z] * fcb[z]).sum()
                        + IntStream.rangeClosed(1, r).mapToLong(z -> (long) fcb[z] * Math.min(fca[z], cnt[fcb[z] + 2]) + (fca[z] > cnt[fcb[z] + 2] ? PS[fca[z]] - PS[cnt[fcb[z] + 2]] : 0)).sum())) : "");
    }
}
