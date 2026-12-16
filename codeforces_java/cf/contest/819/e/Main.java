import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) (n % 2 == 1 ? 3 : 4) instanceof Integer base
                && Stream.concat(n % 2 == 1 ? Stream.of("3 1 2 3", "3 1 2 3") : Stream.of("3 1 2 3", "3 1 2 4", "3 1 3 4", "3 2 3 4"),
                IntStream.range(0, (n - base) / 2).boxed().flatMap(s -> (Integer) (base + 2 * s) instanceof Integer t && (Integer) (t + 1) instanceof Integer u && (Integer) (t + 2) instanceof Integer v
                        ? (t % 2 == 1
                        ? Stream.concat(Stream.of("3 " + u + " " + v + " 1", "3 " + u + " " + v + " 1"), IntStream.range(0, (t - 1) / 2).boxed().flatMap(q -> Stream.of("4 " + u + " " + (2 + 2 * q) + " " + v + " " + (3 + 2 * q), "4 " + u + " " + (2 + 2 * q) + " " + v + " " + (3 + 2 * q))))
                        : Stream.concat(Stream.of("3 " + u + " " + v + " 1", "3 " + u + " " + v + " 2", "4 " + u + " 1 " + v + " 2"), IntStream.range(0, (t - 2) / 2).boxed().flatMap(q -> Stream.of("4 " + u + " " + (3 + 2 * q) + " " + v + " " + (4 + 2 * q), "4 " + u + " " + (3 + 2 * q) + " " + v + " " + (4 + 2 * q)))))
                        : Stream.<String>empty())).collect(Collectors.toList()) instanceof List<String> L
                ? L.size() + "\n" + String.join("\n", L) : "");
    }
}
