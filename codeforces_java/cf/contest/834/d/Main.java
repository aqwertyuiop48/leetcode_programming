
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer k
                && IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : Integer.parseInt(w[1 + i])).toArray() instanceof int[] a
                && new int[n + 2] instanceof int[] cnt && new int[]{1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0} instanceof int[] s && new long[2][n + 2] instanceof long[][] Q && new int[2] instanceof int[] qc
                && IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : -1000000000).toArray() instanceof int[] prev
                && IntStream.rangeClosed(0, n).map(i -> -1000000000).toArray() instanceof int[] cur
                && (Q[0][0] = 1 | ((long) n << 16) | ((long) (n - 1) << 48)) != 0 && (qc[0] = 1) == 1
                && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> s[8] == 0 ? (s[7] < qc[s[6] & 1]  ? (Long) Q[s[6] & 1][s[7]++] instanceof Long x && (s[9] = (int) (x & 65535)) > 0 && (s[10] = (int) ((x >> 16) & 65535)) >= 0 && (s[11] = (int) ((x >> 32) & 65535)) >= 0 && (s[12] = (int) (x >>> 48)) >= 0    && (s[13] = (s[9] + s[10]) >> 1) > 0 && (s[3] = -2000000000) < 0 && (s[4] = s[11]) >= 0 && (s[14] = s[11]) >= 0 && (s[8] = 1) == 1 && false  : (qc[s[6] & 1] = 0) == 0 && (s[7] = 0) == 0 && ++s[6] >= 0    && (qc[s[6] & 1] != 0 ? false : IntStream.rangeClosed(0, n).allMatch(i -> (prev[i] = cur[i]) != Integer.MIN_VALUE && (cur[i] = -1000000000) < 0) && ++s[5] > k ? true      : (Q[0][0] = s[5] | ((long) n << 16) | ((long) (s[5] - 1) << 32) | ((long) (n - 1) << 48)) != 0 && (qc[0] = 1) == 1 && (qc[1] = 0) == 0 && (s[6] = 0) == 0 && false)) : s[8] == 1 ? (s[0] > s[11] + 1 ? (cnt[a[--s[0]]]++ == 0 ? ++s[2] : s[2]) < 0    : s[1] < s[13] ? (cnt[a[++s[1]]]++ == 0 ? ++s[2] : s[2]) < 0    : s[0] < s[11] + 1 ? (--cnt[a[s[0]++]] == 0 ? --s[2] : s[2]) < 0    : s[1] > s[13] ? (--cnt[a[s[1]--]] == 0 ? --s[2] : s[2]) < 0    : (s[8] = 2) < 0) : s[8] == 2 ? (s[14] <= Math.min(s[13] - 1, s[12]) ? (prev[s[14]] + s[2] > s[3] ? ((s[3] = prev[s[14]] + s[2]) != Integer.MIN_VALUE & (s[4] = s[14]) >= 0) : true) && (--cnt[a[s[0]++]] == 0 ? --s[2] : s[2]) >= 0 && ++s[14] < 0 : (s[8] = 3) < 0) : (cur[s[13]] = s[3]) != Integer.MIN_VALUE && (s[9] > s[13] - 1 || (Q[1 - (s[6] & 1)][qc[1 - (s[6] & 1)]++] = s[9] | ((long) (s[13] - 1) << 16) | ((long) s[11] << 32) | ((long) s[4] << 48)) != 0)    && (s[13] + 1 > s[10] || (Q[1 - (s[6] & 1)][qc[1 - (s[6] & 1)]++] = (s[13] + 1) | ((long) s[10] << 16) | ((long) s[4] << 32) | ((long) s[12] << 48)) != 0) && (s[8] = 0) < 0)
                ? prev[n] : "");
    }
}
