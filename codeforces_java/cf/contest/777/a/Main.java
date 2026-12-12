import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new int[]{sc.nextInt()} instanceof int[] x
                && IntStream.iterate(n, i -> i > n - n % 6, i -> i - 1).allMatch(i -> (x[0] = i % 2 == 1 ? (x[0] == 2 ? 2 : 1 - x[0]) : (x[0] == 0 ? 0 : 3 - x[0])) >= 0)
                ? x[0] : "");
    }
}
