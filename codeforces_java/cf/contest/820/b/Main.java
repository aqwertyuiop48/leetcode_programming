import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer a
                && (Integer) IntStream.rangeClosed(1, n - 2).boxed().min(Comparator.comparingInt(k -> Math.abs(180 * k - a * n))).get() instanceof Integer k
                ? "1 2 " + (n - k + 1) : "");
    }
}
