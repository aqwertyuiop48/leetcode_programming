import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) o[2] instanceof Integer c
                && new int[11 * 101 * 101] instanceof int[] pre
                && IntStream.range(0, n).allMatch(i -> ++pre[(o[5 + 3 * i] * 101 + o[3 + 3 * i]) * 101 + o[4 + 3 * i]] > 0)
                && IntStream.range(0, 11 * 10000).allMatch(i -> (pre[((i / 10000) * 101 + i / 100 % 100 + 1) * 101 + i % 100 + 1] += pre[((i / 10000) * 101 + i / 100 % 100) * 101 + i % 100 + 1]
                        + pre[((i / 10000) * 101 + i / 100 % 100 + 1) * 101 + i % 100] - pre[((i / 10000) * 101 + i / 100 % 100) * 101 + i % 100]) >= 0)
                ? IntStream.range(0, q).mapToObj(i -> IntStream.rangeClosed(0, c).map(s -> (pre[(s * 101 + o[3 + 3 * n + 5 * i + 3]) * 101 + o[3 + 3 * n + 5 * i + 4]]
                        - pre[(s * 101 + o[3 + 3 * n + 5 * i + 1] - 1) * 101 + o[3 + 3 * n + 5 * i + 4]] - pre[(s * 101 + o[3 + 3 * n + 5 * i + 3]) * 101 + o[3 + 3 * n + 5 * i + 2] - 1]
                        + pre[(s * 101 + o[3 + 3 * n + 5 * i + 1] - 1) * 101 + o[3 + 3 * n + 5 * i + 2] - 1]) * ((s + o[3 + 3 * n + 5 * i]) % (c + 1))).sum() + "").collect(Collectors.joining("\n")) + "\n" : "");
    }
}
