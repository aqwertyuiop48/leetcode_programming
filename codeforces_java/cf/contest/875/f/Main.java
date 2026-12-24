import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n && Integer.valueOf((int) v[1]) instanceof Integer m
            && IntStream.range(0, m).mapToLong(i -> v[4 + 3 * i] << 20 | i).sorted().toArray() instanceof long[] ks
            && IntStream.rangeClosed(0, n).toArray() instanceof int[] par && IntStream.rangeClosed(0, n).map(i -> 1).toArray() instanceof int[] sz && new boolean[n + 1] instanceof boolean[] cyc
            && new IntUnaryOperator[1] instanceof IntUnaryOperator[] f && ((f[0] = x -> par[x] == x ? x : f[0].applyAsInt(par[x])) != null)
            ? IntStream.range(0, m).mapToLong(j -> Integer.valueOf((int) (ks[m - 1 - j] & 1048575)) instanceof Integer e
                && Integer.valueOf(f[0].applyAsInt((int) v[2 + 3 * e])) instanceof Integer ra && Integer.valueOf(f[0].applyAsInt((int) v[3 + 3 * e])) instanceof Integer rb
                ? (ra - rb == 0 ? (!cyc[ra] && (cyc[ra] = true) ? v[4 + 3 * e] : 0)
                    : (cyc[ra] && cyc[rb] ? 0 : (sz[ra] >= sz[rb] ? ((par[rb] = ra) + (sz[ra] += sz[rb]) >= 0 && (cyc[ra] |= cyc[rb]) | true ? v[4 + 3 * e] : 0) : ((par[ra] = rb) + (sz[rb] += sz[ra]) >= 0 && (cyc[rb] |= cyc[ra]) | true ? v[4 + 3 * e] : 0)))) : 0).sum() : "");
    }
}
