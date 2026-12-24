import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && new PriorityQueue<Long>(Comparator.reverseOrder()) instanceof PriorityQueue<Long> pq && new int[n] instanceof int[] res && new long[1] instanceof long[] sum
                && IntStream.rangeClosed(1, Math.min(n, k + 1)).filter(i -> pq.add((long) o[1 + i] * (1 << 20) + (1048575 - i))).count() >= 0 && IntStream.rangeClosed(k + 1, k + n).map(t -> (t == k + 1 || t > n || pq.add((long) o[1 + t] * (1 << 20) + (1048575 - t))) && pq.poll() instanceof Long top && (Integer) (1048575 - (int) (top & 1048575)) instanceof Integer i && (res[i - 1] = t) > 0 && (sum[0] += (long) (t - i) * (top >> 20)) >= 0 ? 0 : 1).sum() == 0
                ? sum[0] + "\n" + Arrays.stream(res).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
