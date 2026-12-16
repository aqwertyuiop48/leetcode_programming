import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                && (Integer) ((n - 1) / k) instanceof Integer q && (Integer) ((n - 1) % k) instanceof Integer r
                ? (2 * q + (r == 0 ? 0 : r == 1 ? 1 : 2)) + "\n" + IntStream.rangeClosed(2, n).mapToObj(j -> j + " " + (j <= k + 1 ? 1 : j - k) + "\n").collect(Collectors.joining()) : "");
    }
}
