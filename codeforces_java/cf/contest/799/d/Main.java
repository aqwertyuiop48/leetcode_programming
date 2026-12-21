
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer a && (Integer) o[1] instanceof Integer b && (Integer) o[2] instanceof Integer h && (Integer) o[3] instanceof Integer w && (Integer) o[4] instanceof Integer n
                && Arrays.stream(Arrays.copyOfRange(o, 5, 5 + n)).boxed().sorted(Comparator.reverseOrder()).mapToInt(Integer::intValue).toArray() instanceof int[] mu
                && (Integer) Math.min(n, 34) instanceof Integer K
                && new int[K + 2] instanceof int[] suf && new int[2] instanceof int[] kc && new Object[2] instanceof Object[] mem
                && (mem[1] = (Predicate<int[]>) q -> q[1] <= 1 && q[2] <= 1
                        || q[0] < kc[0] && (q[1] <= 1 ? suf[q[0]] >= q[2]
                                : q[2] <= 1 ? suf[q[0]] >= q[1]
                                : suf[q[0]] >= q[1] && suf[q[0]] >= q[2]
                                        && ((HashSet<Long>) mem[0]).add(((long) q[0] << 40) | ((long) q[1] << 20) | q[2])
                                        && (((Predicate<int[]>) mem[1]).test(new int[]{q[0] + 1, (q[1] + mu[q[0]] - 1) / mu[q[0]], q[2]})
                                                || ((Predicate<int[]>) mem[1]).test(new int[]{q[0] + 1, q[1], (q[2] + mu[q[0]] - 1) / mu[q[0]]})))) != null
                && (Integer) IntStream.rangeClosed(0, K).filter(kk -> (kc[0] = kk) >= 0 && (suf[kk] = 1) > 0
                        && IntStream.range(0, kk).map(i -> kk - 1 - i).allMatch(i -> (suf[i] = (int) Math.min(100000L, (long) mu[i] * suf[i + 1])) > 0)
                        && (mem[0] = new HashSet<Long>()) != null
                        && (((Predicate<int[]>) mem[1]).test(new int[]{0, (a + h - 1) / h, (b + w - 1) / w})
                                || (mem[0] = new HashSet<Long>()) != null && ((Predicate<int[]>) mem[1]).test(new int[]{0, (b + h - 1) / h, (a + w - 1) / w})))
                        .findFirst().orElse(-1) instanceof Integer ans
                ? ans : "");
    }
}
