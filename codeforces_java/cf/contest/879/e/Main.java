import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k
                && ((Comparator<int[]>) ((a, b) -> IntStream.range(0, k).allMatch(j -> a[k + j] < b[j]) ? -1 : IntStream.range(0, k).allMatch(j -> b[k + j] < a[j]) ? 1 : 0)) instanceof Comparator<int[]> cmp
                && new TreeSet<int[]>(cmp) instanceof TreeSet<int[]> set && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, k).map(j -> o[2 + i * k + j]).toArray() instanceof int[] v
                        && IntStream.rangeClosed(0, 2 * k).map(j -> j < k ? v[j] : j < 2 * k ? v[j - k] : 1).toArray() instanceof int[] cur
                        && (IntStream.range(0, n + 1).anyMatch(z -> !(set.floor(cur) instanceof int[] e && cmp.compare(e, cur) == 0 && set.remove(e)
                                && IntStream.range(0, k).allMatch(j -> (cur[j] = Math.min(cur[j], e[j])) > Integer.MIN_VALUE && (cur[k + j] = Math.max(cur[k + j], e[k + j])) > Integer.MIN_VALUE) && (cur[2 * k] += e[2 * k]) > 0)) || true)
                        && set.add(cur) && sb.append(set.last()[2 * k]).append('\n') != null)
                ? sb : "");
    }
}
