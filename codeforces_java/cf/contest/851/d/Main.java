import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Long) o[1] instanceof Long x && (Long) o[2] instanceof Long y
                && (Integer) 1000100 instanceof Integer N && new long[2100400] instanceof long[] C && new long[2100400] instanceof long[] S
                && (Integer) (int) IntStream.range(0, n).mapToLong(i -> o[3 + i]).max().getAsLong() instanceof Integer mx
                && IntStream.range(0, n).allMatch(i -> (C[(int) o[3 + i]]++) + (S[(int) o[3 + i]] += o[3 + i]) >= 0)
                && IntStream.range(1, 2100400).allMatch(i -> (C[i] += C[i - 1]) + (S[i] += S[i - 1]) >= 0)
                && new boolean[N + 1] instanceof boolean[] comp
                && IntStream.rangeClosed(2, N).filter(p -> !comp[p]).peek(p -> IntStream.rangeClosed(p, N / p).forEach(m -> comp[m * p] = true)).toArray() instanceof int[] pr
                && (Long) Arrays.stream(pr).mapToLong(p -> IntStream.rangeClosed(1, (mx + p - 1) / p).mapToLong(k -> (Long) (long) Math.min(p - 1, x / y) instanceof Long dd && (Integer) (k * p) instanceof Integer K && (Integer) (int) (K - dd - 1) instanceof Integer mid
                        ? x * (C[mid] - C[K - p]) + y * ((C[K] - C[mid]) * K - (S[K] - S[mid])) : 0).sum()).min().getAsLong() instanceof Long best
                ? Math.min(best, n * x) : "");
    }
}
