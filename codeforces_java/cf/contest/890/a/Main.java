import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && IntStream.range(0, 64).filter(m -> Integer.bitCount(m) == 3 && IntStream.range(0, 6).filter(j -> (m >> j & 1) == 1).mapToLong(j -> o[j]).sum() * 2 == IntStream.range(0, 6).mapToLong(j -> o[j]).sum()).count() > 0 ? "YES" : "NO");
    }
}
