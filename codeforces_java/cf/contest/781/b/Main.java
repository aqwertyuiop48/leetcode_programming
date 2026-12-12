import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, n).mapToObj(i -> t[1 + 2 * i].substring(0, 3)).toArray(String[]::new) instanceof String[] o1
                && IntStream.range(0, n).mapToObj(i -> t[1 + 2 * i].substring(0, 2) + t[2 + 2 * i].charAt(0)).toArray(String[]::new) instanceof String[] o2
                && Arrays.stream(o1).collect(Collectors.groupingBy(s -> s, Collectors.counting())) instanceof Map<String, Long> cnt
                && IntStream.range(0, n).mapToObj(i -> cnt.get(o1[i]) > 1).toArray(Boolean[]::new) instanceof Boolean[] f
                && IntStream.range(0, n + 1).allMatch(z -> IntStream.range(0, n).filter(i -> f[i]).mapToObj(i -> o2[i]).collect(Collectors.toSet()) instanceof Set<String> used
                        && IntStream.range(0, n).allMatch(i -> f[i] || !used.contains(o1[i]) || (f[i] = true)))
                && IntStream.range(0, n).mapToObj(i -> f[i] ? o2[i] : o1[i]).toArray(String[]::new) instanceof String[] res
                ? (Arrays.stream(res).distinct().count() == n ? "YES\n" + String.join("\n", res) : "NO") : "");
    }
}
