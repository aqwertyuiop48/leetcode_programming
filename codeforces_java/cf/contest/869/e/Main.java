import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && Integer.valueOf(v[1]) instanceof Integer m
            && Integer.valueOf(v[2]) instanceof Integer q
            && Integer.valueOf(m + 2) instanceof Integer W
            && IntStream.rangeClosed(0, n + 1).mapToObj(i -> i == 0 ? new int[0] : IntStream.iterate(i, x -> x <= n, x -> x + (x & -x)).toArray()).toArray(int[][]::new) instanceof int[][] upR
            && IntStream.rangeClosed(0, m + 1).mapToObj(i -> i == 0 ? new int[0] : IntStream.iterate(i, x -> x <= m, x -> x + (x & -x)).toArray()).toArray(int[][]::new) instanceof int[][] upC
            && IntStream.rangeClosed(0, n + 1).mapToObj(i -> IntStream.iterate(i, x -> x > 0, x -> x - (x & -x)).toArray()).toArray(int[][]::new) instanceof int[][] dnR
            && IntStream.rangeClosed(0, m + 1).mapToObj(i -> IntStream.iterate(i, x -> x > 0, x -> x - (x & -x)).toArray()).toArray(int[][]::new) instanceof int[][] dnC
            && new long[(n + 2) * (m + 2)] instanceof long[] bit
            && new HashMap<Long, Long>() instanceof HashMap<Long, Long> map
            && new Random(88172645463325252L) instanceof Random rnd
            && ((Predicate<long[]>) a -> upR[(int) a[0]] instanceof int[] pr && upC[(int) a[1]] instanceof int[] pc
                && IntStream.range(0, pr.length * pc.length).filter(t -> (bit[pr[t / pc.length] * W + pc[t % pc.length]] += a[2]) != 1L << 62).count() >= 0) instanceof Predicate<long[]> upd
            && ((ToLongFunction<int[]>) a -> dnR[a[0]] instanceof int[] pr && dnC[a[1]] instanceof int[] pc
                ? IntStream.range(0, pr.length * pc.length).mapToLong(t -> bit[pr[t / pc.length] * W + pc[t % pc.length]]).sum() : 0L) instanceof ToLongFunction<int[]> qry
            ? IntStream.range(0, q).mapToObj(i -> Integer.valueOf(3 + 5 * i) instanceof Integer b
                && Long.valueOf((((long) v[b + 1] * 2501 + v[b + 2]) * 2501 + v[b + 3]) * 2501 + v[b + 4]) instanceof Long key
                ? (v[b] == 3 ? (qry.applyAsLong(new int[]{v[b + 1], v[b + 2]}) == qry.applyAsLong(new int[]{v[b + 3], v[b + 4]}) ? "Yes\n" : "No\n")
                    : (v[b] == 1 ? Long.valueOf(rnd.nextLong()) : Long.valueOf(-map.remove(key))) instanceof Long h
                        && (v[b] == 1 ? map.put(key, h) == null : true)
                        && upd.test(new long[]{v[b + 1], v[b + 2], h}) && upd.test(new long[]{v[b + 1], v[b + 4] + 1, -h})
                        && upd.test(new long[]{v[b + 3] + 1, v[b + 2], -h}) && upd.test(new long[]{v[b + 3] + 1, v[b + 4] + 1, h}) ? "" : "")
                : "").collect(Collectors.joining())
            : "");
    }
}
