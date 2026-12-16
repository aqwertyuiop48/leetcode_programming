import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2] instanceof Integer q
                && new int[200003] instanceof int[] d && new int[200003] instanceof int[] good
                && IntStream.range(0, n).allMatch(i -> ++d[o[3 + 2 * i]] > -1000000 && --d[o[4 + 2 * i] + 1] < 1000000)
                && IntStream.rangeClosed(1, 200001).allMatch(x -> (d[x] += d[x - 1]) >= 0 && (good[x] = good[x - 1] + (d[x] >= k ? 1 : 0)) >= 0)
                ? IntStream.range(0, q).mapToObj(j -> String.valueOf(good[o[4 + 2 * n + 2 * j]] - good[o[3 + 2 * n + 2 * j] - 1])).collect(Collectors.joining("\n")) : "");
    }
}
