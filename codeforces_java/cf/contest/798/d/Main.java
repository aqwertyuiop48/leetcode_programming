import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && IntStream.rangeClosed(1, n).boxed().sorted(Comparator.comparingInt((Integer i) -> -o[i])).mapToInt(Integer::intValue).toArray() instanceof int[] ord
                && IntStream.concat(IntStream.of(ord[0]), IntStream.iterate(1, i -> i < n, i -> i + 2)
                        .map(i -> i + 1 < n ? (o[n + ord[i]] >= o[n + ord[i + 1]] ? ord[i] : ord[i + 1]) : ord[i])).toArray() instanceof int[] res
                ? res.length + "\n" + Arrays.stream(res).mapToObj(String::valueOf).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
