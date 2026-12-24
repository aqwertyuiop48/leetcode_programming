import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer l && (Integer) o[2] instanceof Integer m
                && new long[m] instanceof long[] ca && new long[m] instanceof long[] cb && new long[m] instanceof long[] cc
                && IntStream.range(0, n).allMatch(j -> (cb[o[3 + j] % m]++) + (ca[o[3 + n + j] % m]++) + (cc[o[3 + 2 * n + j] % m]++) >= 0)
                && (java.util.function.BinaryOperator<long[]>) ((x, y) -> IntStream.range(0, m).mapToLong(r -> IntStream.range(0, m).mapToLong(i -> x[i] * y[(r - i + m) % m] % 1000000007L).sum() % 1000000007L).toArray()) instanceof java.util.function.BinaryOperator<long[]> conv
                && new long[][]{ca} instanceof long[][] res && new long[][]{cb} instanceof long[][] bs
                && IntStream.range(0, 20).allMatch(bit -> (((l - 1) >> bit & 1) == 0 || (res[0] = conv.apply(res[0], bs[0])) != null) && (bs[0] = conv.apply(bs[0], bs[0])) != null)
                ? conv.apply(res[0], cc)[0] : "");
    }
}
