import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Integer.valueOf((int) v[1] - 1) instanceof Integer k0
            && IntStream.rangeClosed(1, n).toArray() instanceof int[] a && new int[]{k0, 2} instanceof int[] k && new int[400] instanceof int[] stk && (stk[1] = n) == n
            && IntStream.range(0, 2 * n + 5).anyMatch(z -> k[1] == 0 || !((k[1] -= 2) >= 0 && Integer.valueOf(stk[k[1]]) instanceof Integer l && Integer.valueOf(stk[k[1] + 1]) instanceof Integer r
                && (k[0] <= 0 || r - l < 2 || ((k[0] -= 2) >= -9 && Integer.valueOf((l + r) / 2) instanceof Integer mid
                    && (a[mid - 1] ^= a[mid]) >= 0 && (a[mid] ^= a[mid - 1]) >= 0 && (a[mid - 1] ^= a[mid]) >= 0
                    && (stk[k[1]] = l) >= 0 && (stk[k[1] + 1] = mid) >= 0 && (stk[k[1] + 2] = mid) >= 0 && (stk[k[1] + 3] = r) >= 0 && (k[1] += 4) >= 0))))
            ? (k0 % 2 != 0 || k[0] > 0 ? "-1" : Arrays.stream(a).mapToObj(String::valueOf).collect(Collectors.joining(" "))) : "");
    }
}
