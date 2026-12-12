import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer k
                && new HashMap<String, List<Integer>>() instanceof HashMap<String, List<Integer>> g
                && IntStream.range(0, k).allMatch(i -> g.computeIfAbsent(t[2 + 2 * i], z -> new ArrayList<>()).add(Integer.parseInt(t[3 + 2 * i])))
                && new long[2] instanceof long[] r
                && g.keySet().stream().allMatch(s -> new StringBuilder(s).reverse().toString() instanceof String v
                        && g.get(s).stream().mapToInt(x -> -x).sorted().map(x -> -x).toArray() instanceof int[] a
                        && (s.equals(v)
                            ? (Integer) (int) (2 * IntStream.range(0, a.length / 2).filter(j -> a[2 * j] + a[2 * j + 1] > 0).count()) instanceof Integer q
                                && (r[0] += IntStream.range(0, q).map(j -> a[j]).sum()) > -1e18
                                && (r[1] = Math.max(r[1], Math.max(q > 0 ? -a[q - 1] : 0, q < a.length ? a[q] : 0))) >= 0
                            : !(s.compareTo(v) < 0 && g.containsKey(v)) || g.get(v).stream().mapToInt(x -> -x).sorted().map(x -> -x).toArray() instanceof int[] b
                                && (r[0] += IntStream.range(0, Math.min(a.length, b.length)).map(j -> Math.max(0, a[j] + b[j])).sum()) > -1e18))
                ? r[0] + r[1] : "");
    }
}
