import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer t
                && IntStream.rangeClosed(0, 1000000).toArray() instanceof int[] spf
                && IntStream.rangeClosed(2, 1000).filter(i -> spf[i] == i).allMatch(i -> IntStream.range(0, (1000000 - i * i) / i + 1).map(c -> i * i + c * i).allMatch(j -> spf[j] != j || (spf[j] = i) > 0))
                && new long[200000] instanceof long[] buf && new long[40000] instanceof long[] pd && new int[40000] instanceof int[] sg
                ? IntStream.range(0, t).mapToObj(ti -> IntStream.range(0, 9).mapToLong(i -> Long.parseLong(tk.nextToken())).toArray() instanceof long[] v
                        && (Long) (v[0] * v[1] * v[2]) instanceof Long n && (Long) (v[3] * v[4] * v[5]) instanceof Long m
                        && new HashMap<Integer, Integer>() instanceof HashMap<Integer, Integer> mN && new HashMap<Integer, Integer>() instanceof HashMap<Integer, Integer> mS && new int[1] instanceof int[] cur
                        && IntStream.range(0, 3).allMatch(i -> (cur[0] = (int) v[i]) > 0 && (IntStream.range(0, 25).anyMatch(z -> cur[0] == 1 || mN.merge(spf[cur[0]], 1, Integer::sum) < 0 || (cur[0] /= spf[cur[0]]) < 0) || true))
                        && IntStream.range(6, 9).allMatch(i -> (cur[0] = (int) v[i]) > 0 && (IntStream.range(0, 25).anyMatch(z -> cur[0] == 1 || mS.merge(spf[cur[0]], 1, Integer::sum) < 0 || (cur[0] /= spf[cur[0]]) < 0) || true))
                        && mS.merge(2, 1, Integer::sum) > 0
                        && mN.entrySet().stream().filter(en -> en.getValue() > mS.getOrDefault(en.getKey(), 0)).mapToLong(en -> LongStream.range(0, mS.getOrDefault(en.getKey(), 0) + 1).reduce(1, (x, y) -> x * en.getKey())).toArray() instanceof long[] qs
                        && new int[]{1} instanceof int[] sz && (pd[0] = 1) == 1 && (sg[0] = 1) == 1
                        && Arrays.stream(qs).allMatch(q -> (Integer) sz[0] instanceof Integer base && IntStream.range(0, base).allMatch(j -> pd[j] > m / q || ((pd[sz[0]] = pd[j] * q) > 0 && (sg[sz[0]++] = -sg[j]) != 0)))
                        && (Long) IntStream.range(0, sz[0]).mapToLong(j -> sg[j] * (m / pd[j])).sum() instanceof Long A
                        && (sz[0] = 1) == 1 && (buf[0] = 1) == 1 && new int[2] instanceof int[] b
                        && mS.entrySet().stream().allMatch(en -> (Long) (long) en.getKey() instanceof Long p && (Long) (n / p) instanceof Long lim && (b[0] = 0) == 0 && (b[1] = sz[0]) > 0
                                && IntStream.range(0, en.getValue()).allMatch(tt -> IntStream.range(b[0], b[1]).allMatch(j -> buf[j] > lim || ((buf[sz[0]++] = buf[j] * p) > 0)) && (b[0] = b[1]) >= 0 && (b[1] = sz[0]) > 0))
                        ? String.valueOf(A + sz[0]) : "").collect(Collectors.joining("\n")) : "");
    }
}
