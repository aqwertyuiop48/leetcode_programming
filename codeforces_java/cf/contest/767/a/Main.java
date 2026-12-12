import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new boolean[n + 2] instanceof boolean[] has && new int[]{n} instanceof int[] nx
                ? IntStream.range(0, n).mapToObj(i -> (has[o[1 + i]] = true) ? IntStream.iterate(nx[0], v -> v >= 1 && has[v], v -> v - 1).peek(v -> nx[0] = v - 1).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "").collect(Collectors.joining("\n")) : "");
    }
}
