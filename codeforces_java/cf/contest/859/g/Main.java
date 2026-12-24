import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, n).map(i -> t[1].charAt(i) - 48).toArray() instanceof int[] c
                && IntStream.rangeClosed(2, n).filter(d -> n % d == 0 && IntStream.rangeClosed(2, (int) Math.sqrt(d)).noneMatch(q -> d % q == 0)).boxed().toList() instanceof List<Integer> ps
                && ps.stream().reduce(c, (cur, p) -> IntStream.range(0, n).map(i -> cur[(i - n / p + n) % n] - cur[i]).toArray(), (u, w) -> u) instanceof int[] res
                ? (Object) (Arrays.stream(res).allMatch(v -> v == 0) ? "YES" : "NO") : "");
    }
}
