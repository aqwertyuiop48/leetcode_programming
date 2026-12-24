import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] r0 && Arrays.copyOf(r0, r0.length + 1) instanceof byte[] raw
            && new long[raw.length / 2 + 2] instanceof long[] v && new long[]{-1, 0, 0} instanceof long[] cur
            && IntStream.range(0, raw.length).map(i -> raw[i] >= 48 ? (int) (cur[0] = (cur[0] < 0 ? 0 : cur[0]) * 10 + raw[i] - 48) : raw[i] == 45 ? (int) (cur[2] = 1) : cur[0] < 0 ? 0 : (int) (v[(int) cur[1]++] = cur[2] > 0 ? -cur[0] : cur[0]) + (int) (cur[0] = -1) + (int) (cur[2] = 0)).sum() * 0 == 0
            && Integer.valueOf((int) v[0]) instanceof Integer n
            && IntStream.range(0, n).mapToLong(i -> v[1 + 2 * i]).sorted().distinct().toArray() instanceof long[] xs
            && IntStream.range(0, n).mapToLong(i -> v[2 + 2 * i]).sorted().distinct().toArray() instanceof long[] ys
            && Integer.valueOf(xs.length + ys.length) instanceof Integer V
            && IntStream.range(0, V).toArray() instanceof int[] par && IntStream.range(0, V).map(i -> 1).toArray() instanceof int[] sz && new int[V] instanceof int[] ed
            && new IntUnaryOperator[1] instanceof IntUnaryOperator[] f && ((f[0] = x -> par[x] == x ? x : f[0].applyAsInt(par[x])) != null)
            && IntStream.range(0, n).map(i -> Integer.valueOf(f[0].applyAsInt(Arrays.binarySearch(xs, v[1 + 2 * i]))) instanceof Integer ra && Integer.valueOf(f[0].applyAsInt(xs.length + Arrays.binarySearch(ys, v[2 + 2 * i]))) instanceof Integer rb
                ? (ra - rb == 0 ? ed[ra]++ : sz[ra] >= sz[rb] ? (par[rb] = ra) + (sz[ra] += sz[rb]) + (ed[ra] += ed[rb] + 1) : (par[ra] = rb) + (sz[rb] += sz[ra]) + (ed[rb] += ed[ra] + 1)) : 0).sum() * 0 == 0
            && new long[V + 1] instanceof long[] pw && IntStream.rangeClosed(0, V).mapToLong(i -> i == 0 ? (pw[0] = 1) : (pw[i] = pw[i - 1] * 2 % 1000000007L)).sum() * 0 == 0
            ? IntStream.range(0, V).filter(r -> par[r] == r).mapToLong(r -> pw[sz[r]] - (ed[r] >= sz[r] ? 0 : 1)).reduce(1, (a, b) -> a * b % 1000000007L) : "");
    }
}
