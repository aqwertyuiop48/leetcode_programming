import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new int[n + 2] instanceof int[] st && new int[n + 1] instanceof int[] od
                && IntStream.range(0, m).allMatch(i -> ++st[o[3 + 2 * i] + 1] > 0 && ++od[o[2 + 2 * i]] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[m + 1] instanceof int[] adj && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && IntStream.range(0, m).allMatch(i -> (adj[pt[o[3 + 2 * i]]++] = o[2 + 2 * i]) > 0)
                && new PriorityQueue<Integer>(Comparator.reverseOrder()) instanceof PriorityQueue<Integer> pq
                && IntStream.rangeClosed(1, n).allMatch(v -> od[v] != 0 || pq.add(v))
                && new int[n + 1] instanceof int[] lab && new int[]{n} instanceof int[] cur
                && IntStream.range(0, n).allMatch(z -> pq.poll() instanceof Integer v && (lab[v] = cur[0]--) > 0
                        && IntStream.range(st[v], st[v + 1]).allMatch(e -> --od[adj[e]] != 0 || pq.add(adj[e])))
                ? IntStream.rangeClosed(1, n).mapToObj(v -> "" + lab[v]).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
