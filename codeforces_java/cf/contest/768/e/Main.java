import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc
                ? IntStream.range(0, sc.nextInt()).map(i -> sc.nextInt()).map(s -> (int) IntStream.rangeClosed(1, 20).filter(m -> m * (m + 1) / 2 <= s).count()).reduce(0, (a, b) -> a ^ b) == 0 ? "YES" : "NO" : "");
    }
}
