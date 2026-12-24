import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && new long[]{Long.MAX_VALUE} instanceof long[] cur
                ? IntStream.iterate(n, i -> i >= 1, i -> i - 1).filter(i -> (i < cur[0] ? 1 : 0) + ((cur[0] = Math.min(cur[0], i - o[i])) < 0 ? 0 : 0) == 1).count() : "");
    }
}
