import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] hd && new int[n + 1] instanceof int[] nx
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0) && IntStream.rangeClosed(1, n).allMatch(v -> (nx[v] = hd[o[2 * v - 1]]) > -2 && (hd[o[2 * v - 1]] = v) > 0)
                && new int[n + 1] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = 0) == 0
                && IntStream.range(0, n + 1).allMatch(i -> Stream.iterate(hd[ord[i]], c -> c > 0, c -> nx[c]).allMatch(c -> (ord[sz[0]++] = c) > 0))
                && (Long) IntStream.rangeClosed(1, n).mapToLong(v -> o[2 * v]).sum() instanceof Long tot && tot % 3 == 0 && new long[n + 1] instanceof long[] sub && new ArrayList<Integer>() instanceof ArrayList<Integer> res
                && IntStream.iterate(n, i -> i >= 1, i -> i - 1).allMatch(i -> (Integer) ord[i] instanceof Integer v && (sub[v] += o[2 * v]) > Long.MIN_VALUE
                        && (sub[v] != tot / 3 || o[2 * v - 1] == 0 || res.add(v) && (sub[v] = 0) == 0) && (sub[o[2 * v - 1]] += sub[v]) > Long.MIN_VALUE)
                && res.size() >= 2
                ? res.get(0) + " " + res.get(1) : "-1");
    }
}
