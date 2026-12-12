import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s && sc.next() instanceof String t && new int[26] instanceof int[] f && new boolean[26] instanceof boolean[] d
                && IntStream.range(0, 26).allMatch(i -> (f[i] = -1) < 0)
                && IntStream.range(0, s.length()).allMatch(i -> (Integer) (s.charAt(i) - 97) instanceof Integer a && (Integer) (t.charAt(i) - 97) instanceof Integer b
                        && (f[a] < 0 && f[b] < 0 ? (f[a] = b) >= 0 && (f[b] = a) >= 0 : f[a] - b == 0 && f[b] - a == 0))
                ? IntStream.range(0, s.length()).map(i -> s.charAt(i) - 97).filter(a -> f[a] != a && !d[a] && (d[a] = d[f[a]] = true)).mapToObj(a -> (char) (a + 97) + " " + (char) (f[a] + 97)).toList() instanceof List<String> L
                        ? L.size() + (L.isEmpty() ? "" : "\n" + String.join("\n", L)) : "" : "-1");
    }
}
