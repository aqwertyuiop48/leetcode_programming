import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[1] instanceof Integer k
                && new PriorityQueue<Long>(Comparator.reverseOrder()) instanceof PriorityQueue<Long> pq && new long[n + 1] instanceof long[] tm
                && IntStream.rangeClosed(1, Math.min(k, n)).allMatch(i -> pq.add((o[1 + i] << 20) | i))
                && IntStream.rangeClosed(k + 1, k + n).allMatch(t -> (t > n || pq.add((o[1 + t] << 20) | t)) && (Long) pq.poll() instanceof Long key && (tm[(int) (key & 1048575)] = t) > 0)
                ? IntStream.rangeClosed(1, n).mapToLong(i -> (tm[i] - i) * o[1 + i]).sum() + "\n" + IntStream.rangeClosed(1, n).mapToObj(i -> String.valueOf(tm[i])).collect(Collectors.joining(" ")) : "");
    }
}
