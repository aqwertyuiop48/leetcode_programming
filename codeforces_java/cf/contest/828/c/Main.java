import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] b
                && IntStream.range(0, b.length).filter(i -> b[i] > 32 && (i == 0 || b[i - 1] <= 32)).toArray() instanceof int[] st
                && IntStream.range(0, b.length).filter(i -> b[i] > 32 && (i + 1 == b.length || b[i + 1] <= 32)).map(i -> i + 1).toArray() instanceof int[] en
                && ((java.util.function.IntUnaryOperator) j -> IntStream.range(st[j], en[j]).reduce(0, (acc, i) -> acc * 10 + b[i] - '0')) instanceof java.util.function.IntUnaryOperator num
                && (Integer) num.applyAsInt(0) instanceof Integer n && new int[n + 1] instanceof int[] ts && new int[1] instanceof int[] p
                && IntStream.range(0, n).allMatch(i -> (ts[i] = 1 + p[0]) > 0 && (p[0] += 2 + num.applyAsInt(1 + p[0] + 1)) > 0)
                && IntStream.range(0, n).boxed().flatMapToLong(i -> IntStream.range(0, num.applyAsInt(ts[i] + 1)).mapToLong(j -> ((long) num.applyAsInt(ts[i] + 2 + j) << 17) | i)).sorted().toArray() instanceof long[] key
                && (Integer) Arrays.stream(key).mapToInt(x -> (int) (x >> 17) + en[ts[(int) (x & 131071)]] - st[ts[(int) (x & 131071)]] - 1).max().getAsInt() instanceof Integer tot
                && new char[tot + 2] instanceof char[] res && new int[1] instanceof int[] me
                && Arrays.stream(key).allMatch(x -> (Integer) (int) (x >> 17) instanceof Integer s0 && (Integer) (int) (x & 131071) instanceof Integer i && (Integer) (s0 + en[ts[i]] - st[ts[i]] - 1) instanceof Integer e0
                        && IntStream.rangeClosed(Math.max(s0, me[0] + 1), e0).allMatch(q -> (res[q] = (char) b[st[ts[i]] + q - s0]) != 0) && (me[0] = Math.max(me[0], e0)) >= 0)
                ? IntStream.rangeClosed(1, tot).collect(StringBuilder::new, (sb, q) -> sb.append(res[q] == 0 ? 'a' : res[q]), StringBuilder::append).toString() : "");
    }
}
