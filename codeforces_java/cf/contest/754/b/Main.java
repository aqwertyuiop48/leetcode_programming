import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, 4).mapToObj(i -> sc.next().toCharArray()).toArray(char[][]::new) instanceof char[][] g
                ? IntStream.range(0, 16).filter(p -> g[p / 4][p % 4] == '.').anyMatch(p -> IntStream.range(0, 16).anyMatch(s -> IntStream.of(0, 1, 2, 3).anyMatch(d -> (Integer) new int[]{0, 1, 1, 1}[d] instanceof Integer dr && (Integer) new int[]{1, 0, 1, -1}[d] instanceof Integer dc
                        && IntStream.range(0, 3).allMatch(t -> (Integer) (s / 4 + dr * t) instanceof Integer r && (Integer) (s % 4 + dc * t) instanceof Integer c && r >= 0 && r < 4 && c >= 0 && c < 4 && (g[r][c] == 'x' || r * 4 + c == p))))) ? "YES" : "NO" : "");
    }
}
