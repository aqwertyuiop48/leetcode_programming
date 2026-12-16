import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next().toCharArray()).toArray(char[][]::new) instanceof char[][] g
                ? (n % 3 == 0 && g[0][0] != g[n / 3][0] && g[0][0] != g[2 * n / 3][0] && g[n / 3][0] != g[2 * n / 3][0]
                        && IntStream.range(0, n * m).allMatch(t -> g[t / m][t % m] == g[t / m / (n / 3) * (n / 3)][0])
                        || m % 3 == 0 && g[0][0] != g[0][m / 3] && g[0][0] != g[0][2 * m / 3] && g[0][m / 3] != g[0][2 * m / 3]
                                && IntStream.range(0, n * m).allMatch(t -> g[t / m][t % m] == g[0][t % m / (m / 3) * (m / 3)]) ? "YES" : "NO") : "");
    }
}
