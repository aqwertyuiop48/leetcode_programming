import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s && (Integer) sc.nextInt() instanceof Integer k
                ? k > s.length() ? "impossible" : Math.max(0, k - (int) s.chars().distinct().count()) : "");
    }
}
