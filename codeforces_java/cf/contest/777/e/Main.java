import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new ArrayDeque<int[]>() instanceof ArrayDeque<int[]> stk && new long[2] instanceof long[] s
                && IntStream.range(0, n).mapToObj(i -> new int[]{o[1 + 3 * i], o[2 + 3 * i], o[3 + 3 * i]}).sorted((x, y) -> x[1] != y[1] ? y[1] - x[1] : y[0] - x[0])
                        .allMatch(r -> IntStream.range(0, n).takeWhile(z -> !stk.isEmpty() && stk.peekLast()[0] >= r[1]).allMatch(z -> (s[0] -= stk.pollLast()[2]) >= 0) && stk.add(r) && (s[1] = Math.max(s[1], s[0] += r[2])) > 0)
                ? s[1] : "");
    }
}
