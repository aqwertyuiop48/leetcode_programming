import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String x && sc.next() instanceof String y ? IntStream.range(0, x.length()).allMatch(i -> y.charAt(i) <= x.charAt(i)) ? y : "-1" : "");
    }
}
