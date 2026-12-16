import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer p && (Integer) sc.nextInt() instanceof Integer x
                && (Integer) sc.nextInt() instanceof Integer y && new int[1] instanceof int[] h
                ? IntStream.rangeClosed(-400, 2000).filter(k -> x + 50 * k >= y && x + 50 * k > 0 && (h[0] = (x + 50 * k) / 50 % 475) >= 0
                        && IntStream.range(0, 25).anyMatch(j -> (h[0] = (h[0] * 96 + 42) % 475) + 26 == p)).map(k -> k <= 0 ? 0 : (50 * k + 99) / 100).min().getAsInt() : "");
    }
}
