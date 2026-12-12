import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                ? k == 2 && n >= 5 ? (n - 1) + "\n" + IntStream.range(1, n).mapToObj(i -> i + " " + (i + 1)).collect(Collectors.joining("\n"))
                : k == 3 && n >= 4 ? (3 + 2 * (n - 4)) + "\n1 2\n2 3\n3 4" + IntStream.rangeClosed(5, n).mapToObj(i -> "\n2 " + i + "\n3 " + i).collect(Collectors.joining()) : "-1" : "");
    }
}
