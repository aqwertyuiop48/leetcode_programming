import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                ? (n - 1) / k * 2 + ((n - 1) % k == 0 ? 0 : (n - 1) % k == 1 ? 1 : 2) + "\n"
                + IntStream.rangeClosed(2, n).mapToObj(i -> i + " " + (i - k >= 2 ? i - k : 1)).collect(Collectors.joining("\n")) : "");
    }
}
