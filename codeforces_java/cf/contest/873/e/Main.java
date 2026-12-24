import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n
            && IntStream.range(0, n).mapToLong(i -> v[1 + i] * 4096 + i).sorted().toArray() instanceof long[] kk
            && IntStream.rangeClosed(0, n + 1).map(i -> i >= 1 && i <= n ? (int) (kk[n - i] >> 12) : 0).toArray() instanceof int[] sv
            && IntStream.rangeClosed(0, n + 1).map(i -> i >= 1 && i <= n ? sv[i] - sv[i + 1] : 0).toArray() instanceof int[] df
            && new int[13][n + 2] instanceof int[][] sp && IntStream.rangeClosed(0, n + 1).map(p -> sp[0][p] = p).sum() * 0 == 0
            && IntStream.range(1, 13).map(j -> IntStream.rangeClosed(1, n - (1 << j) + 1).map(p -> sp[j][p] = df[sp[j - 1][p]] >= df[sp[j - 1][p + (1 << (j - 1))]] ? sp[j - 1][p] : sp[j - 1][p + (1 << (j - 1))]).sum()).sum() * 0 == 0
            && new long[]{-1, 0, 0, 0} instanceof long[] bst
            && IntStream.rangeClosed(1, n).map(n1 -> IntStream.rangeClosed((n1 + 1) / 2, Math.min(2 * n1, n - n1 - 1)).map(n2 -> Integer.valueOf(Math.max(Math.max((n1 + 1) / 2, (n2 + 1) / 2), 1)) instanceof Integer lo && Integer.valueOf(Math.min(Math.min(2 * n1, 2 * n2), n - n1 - n2)) instanceof Integer hi && lo <= hi
                && Integer.valueOf(31 - Integer.numberOfLeadingZeros(hi - lo + 1)) instanceof Integer k && Integer.valueOf(sp[k][n1 + n2 + lo]) instanceof Integer x && Integer.valueOf(sp[k][n1 + n2 + hi - (1 << k) + 1]) instanceof Integer y
                && Integer.valueOf(df[x] >= df[y] ? x : y) instanceof Integer p && Long.valueOf(((long) df[n1] * 8192 + df[n1 + n2]) * 8192 + df[p]) instanceof Long key && key > bst[0]
                ? (int) (bst[0] = key) * 0 + (int) (bst[1] = n1) + (int) (bst[2] = n2) + (int) (bst[3] = p - n1 - n2) : 0).sum()).sum() * 0 == 0
            && IntStream.range(0, n).map(i -> -1).toArray() instanceof int[] res
            && IntStream.range(0, (int) (bst[1] + bst[2] + bst[3])).map(i -> res[(int) (kk[n - 1 - i] & 4095)] = i < bst[1] ? 1 : i < bst[1] + bst[2] ? 2 : 3).sum() * 0 == 0
            ? Arrays.stream(res).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
