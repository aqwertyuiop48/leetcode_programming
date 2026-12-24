import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && IntStream.range(0, n).map(i -> v[1 + 2 * i]).distinct().sorted().toArray() instanceof int[] xs
            && IntStream.range(0, n).map(i -> v[2 + 2 * i]).distinct().sorted().toArray() instanceof int[] ys
            && Integer.valueOf(xs.length + ys.length) instanceof Integer N
            && IntStream.range(0, N).toArray() instanceof int[] par
            && IntStream.range(0, N).map(i -> 1).toArray() instanceof int[] sz
            && new IntUnaryOperator[1] instanceof IntUnaryOperator[] find
            && (find[0] = x -> par[x] == x ? x : find[0].applyAsInt(par[x])) != null
            && IntStream.range(0, n).filter(i -> Integer.valueOf(find[0].applyAsInt(Arrays.binarySearch(xs, v[1 + 2 * i]))) instanceof Integer a
                && Integer.valueOf(find[0].applyAsInt(xs.length + Arrays.binarySearch(ys, v[2 + 2 * i]))) instanceof Integer b
                && (a == b.intValue() || ((sz[a] < sz[b] ? (par[a] = b) + (sz[b] += sz[a]) : (par[b] = a) + (sz[a] += sz[b])) > 0))).count() >= 0
            && new long[N] instanceof long[] edges
            && IntStream.range(0, n).filter(i -> (edges[find[0].applyAsInt(Arrays.binarySearch(xs, v[1 + 2 * i]))] += 1) > 0).count() >= 0
            ? String.valueOf(IntStream.range(0, N).filter(r -> par[r] == r).mapToLong(r -> BigInteger.TWO.pow(sz[r]).subtract(BigInteger.valueOf(edges[r] == sz[r] - 1 ? 1 : 0)).mod(BigInteger.valueOf(1000000007L)).longValue()).reduce(1L, (p, q) -> p * q % 1000000007L))
            : "");
    }
}
