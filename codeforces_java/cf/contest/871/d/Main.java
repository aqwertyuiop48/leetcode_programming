import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Integer.valueOf(new String(System.in.readAllBytes()).trim()) instanceof Integer n
            && new int[n + 2] instanceof int[] lp
            && IntStream.rangeClosed(2, 1000).filter(p -> p <= n / p && lp[p] == 0 && (lp[p] = p) > 0 && IntStream.rangeClosed(p, n / p).filter(t -> lp[p * t] == 0 && (lp[p * t] = p) > 0).count() >= 0).count() >= 0
            && IntStream.rangeClosed(2, n).filter(i -> lp[i] == 0 && (lp[i] = i) > 0).count() >= 0
            && new long[n + 2] instanceof long[] phi
            && (phi[1] = 1) == 1
            && IntStream.rangeClosed(2, n).filter(i -> (phi[i] = (i / lp[i]) % lp[i] == 0 ? phi[i / lp[i]] * lp[i] : phi[i / lp[i]] * (lp[i] - 1)) > 0).count() >= 0
            && Long.valueOf(IntStream.rangeClosed(2, n).mapToLong(i -> phi[i]).sum() - (n - 1)) instanceof Long coprimeAll
            && Long.valueOf(IntStream.rangeClosed(n / 2 + 1, n).filter(i -> i >= 2 && lp[i] == i).count()) instanceof Long I
            && Long.valueOf(n < 2 ? 0L : (long) (n - 1) * (n - 2) / 2) instanceof Long totalPairs
            && new long[n + 3] instanceof long[] cnt
            && IntStream.rangeClosed(2, n).filter(i -> !(lp[i] == i && i > n / 2) && (cnt[lp[i]] += 1) > 0).count() >= 0
            && new long[n + 3] instanceof long[] suf
            && IntStream.rangeClosed(0, n).map(i -> n - i).filter(i -> (suf[i] = suf[i + 1] + cnt[i]) >= 0).count() >= 0
            && Long.valueOf((IntStream.rangeClosed(2, n).mapToLong(l -> cnt[l] * suf[n / l + 1]).sum() - IntStream.rangeClosed(2, n).filter(l -> (long) l * l > n).mapToLong(l -> cnt[l]).sum()) / 2) instanceof Long d3
            && Long.valueOf(coprimeAll - (I * (n - 1 - I) + I * (I - 1) / 2) - d3) instanceof Long d2
            ? String.valueOf((totalPairs - coprimeAll) + 2 * d2 + 3 * d3)
            : "");
    }
}
