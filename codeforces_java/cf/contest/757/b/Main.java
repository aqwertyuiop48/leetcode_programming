import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new int[100001] instanceof int[] c && IntStream.range(0, o[0]).allMatch(i -> ++c[o[1 + i]] > 0)
                ? Math.max(1, IntStream.rangeClosed(2, 100000).map(d -> IntStream.iterate(d, x -> x <= 100000, x -> x + d).map(x -> c[x]).sum()).max().getAsInt()) : "");
    }
}
