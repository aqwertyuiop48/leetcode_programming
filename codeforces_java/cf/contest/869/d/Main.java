import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToLong(Long::parseLong).toArray() instanceof long[] v
            && Long.valueOf(v[0]) instanceof Long n
            && Integer.valueOf((int) v[1]) instanceof Integer m
            && Long.valueOf(1000000007L) instanceof Long MOD
            && IntStream.range(0, 2 * m).mapToLong(i -> v[2 + i]).flatMap(x -> IntStream.range(0, 31).mapToLong(d -> x >> d).filter(y -> y >= 1)).distinct().sorted().toArray() instanceof long[] extra
            && LongStream.concat(LongStream.of(1L), Arrays.stream(extra)).distinct().sorted().toArray() instanceof long[] key
            && Integer.valueOf(key.length) instanceof Integer K
            && IntStream.range(0, K).mapToLong(i -> (1 + IntStream.range(0, 2).mapToLong(c -> 2 * key[i] + c).filter(ch -> ch <= n && Arrays.binarySearch(key, ch) < 0)
                .map(ch -> IntStream.range(0, 31).mapToLong(d -> Math.max(0L, Math.min(n, ((ch + 1) << d) - 1) - (ch << d) + 1)).sum()).sum()) % MOD).toArray() instanceof long[] w
            && IntStream.range(0, K).mapToObj(i -> IntStream.range(0, K).filter(j -> j != i).flatMap(j -> IntStream.range(0, (key[i] / 2 == key[j] && key[i] > 1 || key[j] / 2 == key[i] && key[j] > 1 ? 1 : 0)
                + (int) IntStream.range(0, m).filter(e -> v[2 + 2 * e] == key[i] && v[3 + 2 * e] == key[j] || v[2 + 2 * e] == key[j] && v[3 + 2 * e] == key[i]).count()).map(t -> j)).toArray()).toArray(int[][]::new) instanceof int[][] adj
            && new boolean[K] instanceof boolean[] vis
            && new LongUnaryOperator[1] instanceof LongUnaryOperator[] rec
            && (rec[0] = x -> (vis[(int) x] = true) && Long.valueOf((w[(int) x] + Arrays.stream(adj[(int) x]).filter(y -> !vis[y]).mapToLong(y -> rec[0].applyAsLong(y)).sum()) % MOD) instanceof Long r && !(vis[(int) x] = false) ? r : 0L) != null
            ? String.valueOf(IntStream.range(0, K).mapToLong(i -> w[i] * rec[0].applyAsLong(i) % MOD).sum() % MOD)
            : "");
    }
}
