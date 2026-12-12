import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer l && (Integer) o[2] instanceof Integer r && new int[n + 1] instanceof int[] at
                && IntStream.range(0, n).allMatch(i -> (at[o[3 + n + i]] = i) >= 0) && new long[n] instanceof long[] b && new long[]{Long.MIN_VALUE / 4} instanceof long[] prev
                && IntStream.rangeClosed(1, n).allMatch(k -> (Integer) at[k] instanceof Integer i && (prev[0] = Math.max(prev[0] + 1, (long) l - o[3 + i])) > Long.MIN_VALUE && (b[i] = o[3 + i] + prev[0]) <= r)
                ? Arrays.stream(b).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "-1");
    }
}
