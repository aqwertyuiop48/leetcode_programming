
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new HashMap<Integer, Integer>() instanceof HashMap<Integer, Integer> pm && new HashMap<Integer, Integer>() instanceof HashMap<Integer, Integer> memo
                && new int[4000000] instanceof int[] stk && new int[8] instanceof int[] h && memo.put(0, 0) == null
                && IntStream.range(0, n).allMatch(i -> (h[0] = o[1 + i]) > 0
                        && (IntStream.rangeClosed(2, 31623).anyMatch(d -> d * d > h[0] || h[0] % d == 0 && (h[1] = 0) == 0
                                && (IntStream.range(0, 31).anyMatch(z -> h[0] % d != 0 || (h[0] /= d) < 0 || ++h[1] < 0) || true) && pm.merge(d, 1 << h[1], (u, v) -> u | v) != null && false) || true)
                        && (h[0] == 1 || pm.merge(h[0], 2, (u, v) -> u | v) != null))
                && pm.values().stream().allMatch(root -> (stk[0] = root) >= 0 && (h[2] = 1) > 0
                        && (IntStream.range(0, 5000000).anyMatch(z -> h[2] == 0 || (h[3] = stk[h[2] - 1]) >= 0
                                && (memo.containsKey(h[3]) ? --h[2] >= 0
                                        : (h[4] = 0) == 0 && IntStream.rangeClosed(1, 30).filter(k -> (h[3] >> k) != 0).allMatch(k -> memo.containsKey(((h[3] >> k) | (h[3] & ((1 << k) - 1))) & ~1) || (stk[h[2]++] = ((h[3] >> k) | (h[3] & ((1 << k) - 1))) & ~1) >= 0 && ++h[4] > 0)
                                                && (h[4] > 0 || memo.put(h[3], Long.numberOfTrailingZeros(~IntStream.rangeClosed(1, 30).filter(k -> (h[3] >> k) != 0).mapToLong(k -> 1L << memo.get(((h[3] >> k) | (h[3] & ((1 << k) - 1))) & ~1)).reduce(0L, (u, v) -> u | v))) != null && --h[2] >= 0)) && false) || true)
                        && (h[5] ^= memo.get(root)) >= 0)
                ? h[5] != 0 ? "Mojtaba" : "Arpa" : "");
    }
}
