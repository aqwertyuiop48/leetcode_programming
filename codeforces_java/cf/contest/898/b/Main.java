import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner s
            && Integer.valueOf(s.nextInt()) instanceof Integer n
            && Integer.valueOf(s.nextInt()) instanceof Integer a
            && Integer.valueOf(s.nextInt()) instanceof Integer b
            && IntStream.rangeClosed(0, n / a).filter(x -> (n - a * x) % b == 0).findFirst() instanceof OptionalInt o
            ? o.isPresent() ? "YES\n" + o.getAsInt() + " " + (n - a * o.getAsInt()) / b : "NO" : "");
    }
}
