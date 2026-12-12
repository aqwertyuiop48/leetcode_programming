import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && IntStream.range(0, 61).mapToObj(k -> IntStream.range(0, 2).mapToObj(tp -> IntStream.range(0, n).mapToObj(u -> new BitSet(n)).toArray(BitSet[]::new)).toArray(BitSet[][]::new)).toArray(BitSet[][][]::new) instanceof BitSet[][][] cn
                && IntStream.range(0, m).allMatch(e -> IntStream.of(0).peek(z -> cn[0][o[4 + 3 * e]][o[2 + 3 * e] - 1].set(o[3 + 3 * e] - 1)).sum() == 0)
                && IntStream.range(1, 61).allMatch(k -> IntStream.range(0, 2).allMatch(tp -> IntStream.range(0, n).allMatch(u -> cn[k - 1][tp][u].stream().peek(v -> cn[k][tp][u].or(cn[k - 1][1 - tp][v])).sum() >= 0)))
                && new BitSet[]{new BitSet(n), null} instanceof BitSet[] S && new long[]{0, 0} instanceof long[] a && IntStream.of(0).peek(z -> S[0].set(0)).sum() == 0
                && IntStream.iterate(60, k -> k >= 0, k -> k - 1).allMatch(k -> (S[1] = new BitSet(n)) != null && S[0].stream().peek(v -> S[1].or(cn[k][(int) a[1]][v])).sum() >= 0
                        && (S[1].isEmpty() || (a[0] += 1L << k) > 0 && (a[1] ^= 1) >= 0 && (S[0] = S[1]) != null))
                ? (a[0] > 1000000000000000000L ? -1 : a[0]) : "");
    }
}
