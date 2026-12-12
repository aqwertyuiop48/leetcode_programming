import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && IntStream.rangeClosed(1, n).allMatch(x -> o[o[x]] == o[x])
                && IntStream.rangeClosed(1, n).map(x -> o[x]).distinct().sorted().toArray() instanceof int[] h && new int[n + 1] instanceof int[] idx && IntStream.range(0, h.length).allMatch(i -> (idx[h[i]] = i + 1) > 0)
                ? h.length + "\n" + IntStream.rangeClosed(1, n).mapToObj(x -> String.valueOf(idx[o[x]])).collect(Collectors.joining(" ")) + "\n" + Arrays.stream(h).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "-1");
    }
}
