import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new boolean[n + 1] instanceof boolean[] vis
                && (Long) IntStream.rangeClosed(1, n).filter(i -> !vis[i] && Stream.iterate(i, j -> !vis[j], j -> o[j]).allMatch(j -> vis[j] = true)).count() instanceof Long c
                ? (c > 1 ? c : 0) + (IntStream.range(0, n).map(i -> o[1 + n + i]).sum() % 2 == 0 ? 1 : 0) : "");
    }
}
