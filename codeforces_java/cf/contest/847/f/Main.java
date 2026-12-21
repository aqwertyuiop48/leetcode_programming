
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2] instanceof Integer m && (Integer) o[3] instanceof Integer a
                && new int[n + 1] instanceof int[] cnt && new int[n + 1] instanceof int[] last && new long[2] instanceof long[] h
                && IntStream.range(0, a).allMatch(t -> ++cnt[o[4 + t]] > 0 && (last[o[4 + t]] = t + 1) > 0)
                && (Integer) (m - a) instanceof Integer r
                ? IntStream.rangeClosed(1, n).mapToObj(i -> (Integer) (cnt[i] + r) instanceof Integer ci && (Integer) (r > 0 ? m : last[i]) instanceof Integer li
                        && (ci == 0 || IntStream.rangeClosed(1, n).filter(j -> j != i && (cnt[j] > ci || cnt[j] == ci && last[j] < li)).count() >= k)
                                ? "3"
                                : cnt[i] == 0 ? "2"
                                        : IntStream.rangeClosed(1, n).filter(j -> j != i && (cnt[j] > cnt[i] || cnt[j] == cnt[i] && last[j] < last[i])).count() + (h[0] = 0)
                                                + IntStream.rangeClosed(1, n).filter(j -> j != i && !(cnt[j] > cnt[i] || cnt[j] == cnt[i] && last[j] < last[i])).map(j -> cnt[i] - cnt[j] + 1).sorted().takeWhile(x -> (h[0] += x) <= r).count() >= k ? "2" : "1")
                        .collect(Collectors.joining(" ")) : "");
    }
}
