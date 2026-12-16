import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                ? IntStream.of(a).anyMatch(x -> x % 2 == 1) ? "First" : "Second" : "");
    }
}
