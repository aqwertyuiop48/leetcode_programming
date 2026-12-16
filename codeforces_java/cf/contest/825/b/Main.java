import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, 10).mapToObj(i -> sc.next()).toArray(String[]::new) instanceof String[] g
                ? IntStream.range(0, 400).anyMatch(z -> (Integer) (z / 4 % 100 / 10) instanceof Integer r && (Integer) (z / 4 % 10) instanceof Integer c
                        && (Integer) new int[]{0, 1, 1, 1}[z % 4] instanceof Integer dr && (Integer) new int[]{1, 0, 1, -1}[z % 4] instanceof Integer dc
                        && r + 4 * dr < 10 && c + 4 * dc >= 0 && c + 4 * dc < 10
                        && IntStream.range(0, 5).filter(k -> g[r + k * dr].charAt(c + k * dc) == 'X').count() == 4
                        && IntStream.range(0, 5).filter(k -> g[r + k * dr].charAt(c + k * dc) == '.').count() == 1) ? "YES" : "NO" : "");
    }
}
