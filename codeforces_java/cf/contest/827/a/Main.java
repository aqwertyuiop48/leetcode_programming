import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] ts && new int[raw.length / 2 + 8] instanceof int[] te && new int[2] instanceof int[] pc
                && IntStream.rangeClosed(0, raw.length).allMatch(i -> ((i < raw.length && raw[i] > 32) ? (i == 0 || raw[i - 1] <= 32) && (ts[pc[0]] = i) >= 0 : i > 0 && raw[i - 1] > 32 && (te[pc[0]++] = i) >= 0) || true)
                && ((java.util.function.IntUnaryOperator) (k -> IntStream.range(ts[k], te[k]).reduce(0, (a, i) -> a * 10 + raw[i] - 48))) instanceof java.util.function.IntUnaryOperator num
                && (Integer) num.applyAsInt(0) instanceof Integer n
                && new byte[2000005] instanceof byte[] res && new int[]{1, 0} instanceof int[] cur
                && IntStream.range(0, n).allMatch(i -> (Integer) cur[0] instanceof Integer si && (Integer) (te[si] - ts[si]) instanceof Integer len && (Integer) num.applyAsInt(si + 1) instanceof Integer k
                        && new int[]{0} instanceof int[] prev
                        && IntStream.range(0, k).allMatch(j -> (Integer) num.applyAsInt(si + 2 + j) instanceof Integer p
                                && IntStream.range(Math.max(p, prev[0]), p + len).allMatch(x -> (res[x - 1] = raw[ts[si] + x - p]) > 0)
                                && (prev[0] = p + len) > 0 && (cur[1] = Math.max(cur[1], p + len - 1)) > 0)
                        && (cur[0] += k + 2) > 0)
                ? IntStream.range(0, cur[1]).collect(StringBuilder::new, (b, i) -> b.append(res[i] == 0 ? 'a' : (char) res[i]), StringBuilder::append).append('\n').toString() : "");
    }
}
