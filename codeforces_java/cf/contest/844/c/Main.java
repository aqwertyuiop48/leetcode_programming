import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> o[1 + i])).mapToInt(x -> x).toArray() instanceof int[] ord
                && new int[n] instanceof int[] p && IntStream.range(0, n).allMatch(r -> (p[ord[r]] = r) >= 0)
                && new int[n] instanceof int[] comp && new int[2] instanceof int[] w
                && IntStream.range(0, n).allMatch(s -> comp[s] != 0 || (++w[0]) > 0 && (w[1] = s) >= 0
                        && (IntStream.range(0, n + 1).anyMatch(z -> comp[w[1]] != 0 || (comp[w[1]] = w[0]) > 0 && (w[1] = p[w[1]]) >= 0 && false) || true))
                && IntStream.range(0, n).boxed().collect(Collectors.groupingBy(i -> comp[i], LinkedHashMap::new, Collectors.toList())) instanceof Map<Integer, List<Integer>> g
                ? w[0] + "\n" + g.values().stream().map(l -> l.size() + " " + l.stream().map(i -> "" + (i + 1)).collect(Collectors.joining(" "))).collect(Collectors.joining("\n")) : "");
    }
}
