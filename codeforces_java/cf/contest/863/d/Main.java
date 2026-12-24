import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) o[2] instanceof Integer m
                ? IntStream.range(0, m).mapToObj(i -> Integer.toString(o[2 + IntStream.range(0, q).map(j -> q - 1 - j).reduce(o[3 + n + 3 * q + i], (p, j) -> p >= o[3 + n + 3 * j + 1] && p <= o[3 + n + 3 * j + 2]
                    ? o[3 + n + 3 * j] == 1 ? p == o[3 + n + 3 * j + 1] ? o[3 + n + 3 * j + 2] : p - 1 : o[3 + n + 3 * j + 1] + o[3 + n + 3 * j + 2] - p : p)])).collect(Collectors.joining(" ")) : "");
    }
}
