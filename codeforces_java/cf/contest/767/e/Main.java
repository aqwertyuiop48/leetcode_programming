import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new long[]{o[1], 0} instanceof long[] s && new boolean[n] instanceof boolean[] ch
                && new PriorityQueue<long[]>((x, y) -> Long.compare(x[0], y[0])) instanceof PriorityQueue<long[]> pq
                && IntStream.range(0, n).allMatch(i -> (o[2 + i] % 100 == 0 || pq.add(new long[]{(long) o[2 + n + i] * (100 - o[2 + i] % 100), i}) && (s[0] -= o[2 + i] % 100) > -1e18)
                        && (s[0] >= 0 || pq.poll() instanceof long[] x && (ch[(int) x[1]] = true) && (s[0] += 100) > -1e18 && (s[1] += x[0]) >= 0))
                ? s[1] + "\n" + IntStream.range(0, n).mapToObj(i -> ch[i] ? (o[2 + i] / 100 + 1) + " 0" : (o[2 + i] / 100) + " " + (o[2 + i] % 100)).collect(Collectors.joining("\n")) : "");
    }
}
