import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[1]) instanceof Integer m && new int[]{2} instanceof int[] p
                ? (IntStream.range(0, m).anyMatch(g -> (Integer) Integer.parseInt(t[p[0]++]) instanceof Integer k && IntStream.range(0, k).map(i -> Integer.parseInt(t[p[0] + i])).boxed().collect(Collectors.toSet()) instanceof Set<Integer> s
                        && (p[0] += k) > 0 && s.stream().noneMatch(x -> s.contains(-x))) ? "YES" : "NO") : "");
    }
}
