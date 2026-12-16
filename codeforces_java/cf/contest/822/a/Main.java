import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) Math.min(sc.nextInt(), sc.nextInt()) instanceof Integer m
                ? IntStream.rangeClosed(1, m).reduce(1, (x, y) -> x * y) : "");
    }
}
