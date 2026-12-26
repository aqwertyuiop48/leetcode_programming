import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Integer.valueOf(new String(System.in.readAllBytes()).trim()) instanceof Integer n
            && new int[n + 2] instanceof int[] lp
            && IntStream.rangeClosed(1, n / 2).filter(t -> (lp[2 * t] = 2) > 0).count() >= 0
            && IntStream.rangeClosed(1, 1600).map(k -> 2 * k + 1).filter(p -> p <= n / p && lp[p] == 0 && (lp[p] = p) > 0 && IntStream.rangeClosed(p / 2, (n / p - 1) / 2).filter(u -> lp[p * (2 * u + 1)] == 0 && (lp[p * (2 * u + 1)] = p) > 0).count() >= 0).count() >= 0
            && new int[n + 2] instanceof int[] phi
            && (phi[1] = 1) == 1
            && new int[n / 2 + 3] instanceof int[] suf
            && Long.valueOf(IntStream.rangeClosed(2, n).mapToLong(i -> (long) ((lp[i] += lp[i] == 0 ? i : 0) * 0 + (lp[i] > n / 2 ? 0 : suf[lp[i]]++) * 0 + (phi[i] = lp[i / lp[i]] == lp[i] ? phi[i / lp[i]] * lp[i] : phi[i / lp[i]] * (lp[i] - 1)))).sum() - (n - 1)) instanceof Long coprimeAll
            && IntStream.rangeClosed(0, n / 2).map(i -> n / 2 - i).filter(i -> (suf[i] += suf[i + 1]) >= 0).count() >= 0
            && Long.valueOf(n < 2 ? 0 : n - 1 - suf[2]) instanceof Long I
            && Long.valueOf(n < 2 ? 0L : (long) (n - 1) * (n - 2) / 2) instanceof Long totalPairs
            && Long.valueOf(IntStream.rangeClosed(2, n / 2).mapToLong(l -> suf[l] == suf[l + 1] ? 0L : (long) (suf[l] - suf[l + 1]) * (suf[n / l + 1] - ((long) l * l > n ? 1 : 0))).sum() / 2) instanceof Long d3
            && Long.valueOf(coprimeAll - (I * (n - 1 - I) + I * (I - 1) / 2) - d3) instanceof Long d2
            ? String.valueOf((totalPairs - coprimeAll) + 2 * d2 + 3 * d3)
            : "");
    }
}
