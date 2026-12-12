import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> o[2 + 2 * i])).mapToInt(i -> i).toArray() instanceof int[] id
                && new PriorityQueue<Integer>() instanceof PriorityQueue<Integer> pq && new long[]{0, 0, 0} instanceof long[] best
                && Arrays.stream(id).allMatch(i -> pq.add(o[3 + 2 * i]) && (pq.size() <= k || pq.poll() != null)
                        && (pq.size() < k || pq.peek() - o[2 + 2 * i] + 1 <= best[0] || (best[0] = pq.peek() - o[2 + 2 * i] + 1) + (best[1] = o[2 + 2 * i]) + (best[2] = pq.peek()) != 0.5))
                ? best[0] + "\n" + (best[0] == 0 ? IntStream.rangeClosed(1, k) : IntStream.range(0, n).filter(i -> o[2 + 2 * i] <= best[1] && o[3 + 2 * i] >= best[2]).limit(k).map(i -> i + 1)).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
