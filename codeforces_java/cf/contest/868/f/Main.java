import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && Integer.valueOf(v[1]) instanceof Integer k
            && new int[n + 2] instanceof int[] a
            && IntStream.rangeClosed(1, n).filter(i -> (a[i] = v[1 + i]) >= 0).count() >= 0
            && new int[n + 2] instanceof int[] cnt
            && new long[][]{new long[n + 1], new long[n + 1]} instanceof long[][] dps
            && IntStream.rangeClosed(1, n).filter(i -> (dps[0][i] = 1000000000000L) > 0).count() >= 0
            && new int[16 + 24 * (n + 2)] instanceof int[] N
            && new long[16 + 24 * (n + 2)] instanceof long[] X
            && new int[5 * n + 20] instanceof int[] ID
            && IntStream.range(0, 5 * n + 20).filter(i -> (ID[i] = i) >= 0).count() >= 0
            && new int[3] instanceof int[] H
            && new int[2] instanceof int[] par
            && new int[2] instanceof int[] mw
            && IntStream.rangeClosed(1, k).filter(j ->
                dps[j & 1] instanceof long[] cu
                && dps[1 - (j & 1)] instanceof long[] pr
                && (par[0] = 0) + (mw[0] = 1) + (mw[1] = 0) >= 0
                && Integer.valueOf((j + n) >> 1) instanceof Integer rm
                && Integer.valueOf(Math.min(rm - 1, j == 1 ? 0 : n - 1)) instanceof Integer rh
                && (N[16] = 0) + (N[17] = rm) + (N[18] = rm + Math.max(0, 2 - j)) + (N[19] = N[18] + Math.max(0, j - 2)) + (N[20] = N[19] + rh - j + 2)
                    + (N[21] = 0) + (N[22] = 1) + (N[23] = j - 1) + (N[24] = rm) + (N[25] = j) + (N[26] = n) + (N[27] = j == 1 ? 0 : n - 1) > -999999999
                && (X[16] = Long.MAX_VALUE) > 0
                && (H[0] = rm) + (H[1] = rh + 1) + (H[2] = N[20]) > 0
                && IntStream.range(0, 20).filter(d -> mw[0] > 0
                    && Integer.valueOf(par[0]) instanceof Integer cp
                    && Integer.valueOf(mw[0]) instanceof Integer mm
                    && Integer.valueOf(16 + 12 * cp * (n + 2)) instanceof Integer b0
                    && (X[0] = 0) + (N[0] = b0 - 12) + (N[1] = 0) < Long.MAX_VALUE
                    && Arrays.stream(ID, 0, H[2]).mapToLong(e -> 0L * (
                        (e >= N[1] ? (N[0] += 12) + (N[1] = N[N[0] + 4]) + (N[2] = N[N[0] + 1]) + (N[3] = N[N[0] + 2]) + (N[4] = N[N[0] + 3]) + (N[5] = N[N[0]]) + (N[6] = N[N[0] + 5]) + (N[7] = N[N[0] + 6]) + (N[8] = N[N[0] + 7]) : 0)
                        + (e < N[2] ? (X[0] += cnt[a[N[6] + 1 + e - N[5]]]++)
                        : e < N[3] ? (X[0] += cnt[a[N[7] - 1 - e + N[2]]]++)
                        : e < N[4] ? (X[0] -= --cnt[a[N[7] + e - N[3]]])
                        : (X[N[0]] = Math.min(X[N[0]], (pr[N[8] + e - N[4]] + (X[0] -= --cnt[a[N[8] + e - N[4]]])) * 1048576L + N[8] + e - N[4]))))).sum() == 0
                    && IntStream.rangeClosed(H[1], H[0]).map(x -> cnt[a[x]] = 0).sum() == 0
                    && (H[0] = 0) + (H[1] = 1) + (H[2] = 0) + (mw[1] = 0) >= 0
                    && IntStream.range(0, mm).filter(t ->
                        Integer.valueOf(b0 + 12 * t) instanceof Integer bt
                        && Integer.valueOf(N[bt + 8]) instanceof Integer mid
                        && Integer.valueOf((int) (X[bt] & 1048575)) instanceof Integer bi
                        && (cu[mid] = X[bt] >> 20) >= 0
                        && (N[bt + 9] <= mid - 1
                            ? (Integer.valueOf((N[bt + 9] + mid - 1) >> 1) instanceof Integer mL
                            && Integer.valueOf(Math.min(mL - 1, bi)) instanceof Integer hL
                            && Integer.valueOf(16 + 12 * ((1 - cp) * (n + 2) + mw[1])) instanceof Integer cL
                            && (N[cL] = H[2]) + (N[cL + 5] = H[0]) + (N[cL + 6] = H[1]) + (N[cL + 7] = N[bt + 7]) + (N[cL + 8] = mL) + (N[cL + 1] = H[2] + mL - H[0]) + (N[cL + 2] = N[cL + 1] + Math.max(0, H[1] - N[bt + 7])) + (N[cL + 3] = N[cL + 2] + Math.max(0, N[bt + 7] - H[1])) + (N[cL + 4] = N[cL + 3] + hL - N[bt + 7] + 1) + (N[cL + 9] = N[bt + 9]) + (N[cL + 10] = mid - 1) + (N[cL + 11] = bi) > -999999999
                            && (X[cL] = Long.MAX_VALUE) > 0
                            && (H[0] = mL) + (H[1] = hL + 1) + (H[2] = N[cL + 4]) + (mw[1] += 1) > -999999999)
                            : true)
                        && (mid + 1 <= N[bt + 10]
                            ? (Integer.valueOf((mid + 1 + N[bt + 10]) >> 1) instanceof Integer mR
                            && Integer.valueOf(Math.min(mR - 1, N[bt + 11])) instanceof Integer hR
                            && Integer.valueOf(16 + 12 * ((1 - cp) * (n + 2) + mw[1])) instanceof Integer cR
                            && (N[cR] = H[2]) + (N[cR + 5] = H[0]) + (N[cR + 6] = H[1]) + (N[cR + 7] = bi) + (N[cR + 8] = mR) + (N[cR + 1] = H[2] + mR - H[0]) + (N[cR + 2] = N[cR + 1] + Math.max(0, H[1] - bi)) + (N[cR + 3] = N[cR + 2] + Math.max(0, bi - H[1])) + (N[cR + 4] = N[cR + 3] + hR - bi + 1) + (N[cR + 9] = mid + 1) + (N[cR + 10] = N[bt + 10]) + (N[cR + 11] = N[bt + 11]) > -999999999
                            && (X[cR] = Long.MAX_VALUE) > 0
                            && (H[0] = mR) + (H[1] = hR + 1) + (H[2] = N[cR + 4]) + (mw[1] += 1) > -999999999)
                            : true)).count() >= 0
                    && (mw[0] = mw[1]) + (par[0] = 1 - cp) >= 0).count() >= 0).count() >= 0
            ? String.valueOf(dps[k & 1][n])
            : "");
    }
}
