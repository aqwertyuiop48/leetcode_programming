import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && new int[n + 1] instanceof int[] off && new int[]{2 + k} instanceof int[] p
                && IntStream.rangeClosed(1, n).allMatch(i -> (off[i] = p[0]) >= 0 && (p[0] += o[p[0]] + 1) > 0)
                && new int[n + 1] instanceof int[] colr && new int[n + 1] instanceof int[] it && new ArrayList<Integer>() instanceof ArrayList<Integer> res && new ArrayDeque<Integer>() instanceof ArrayDeque<Integer> stk
                && IntStream.range(0, k).allMatch(j -> (Integer) o[2 + j] instanceof Integer s && (colr[s] == 2 || colr[s] == 0 && stk.add(s) && (colr[s] = 1) > 0
                        && Stream.generate(() -> 0).takeWhile(z -> !stk.isEmpty()).allMatch(z -> (Integer) stk.peekLast() instanceof Integer v
                            && (it[v] < o[off[v]] ? (Integer) o[off[v] + 1 + it[v]++] instanceof Integer u && (colr[u] == 2 || colr[u] == 0 && stk.add(u) && (colr[u] = 1) > 0)
                                : stk.pollLast() != null && (colr[v] = 2) > 0 && res.add(v)))))
                ? res.size() + "\n" + res.stream().map(String::valueOf).collect(Collectors.joining(" ")) : "-1");
    }
}
