import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && (Integer) sc.nextInt() instanceof Integer x
                && new int[][]{new int[1024]} instanceof int[][] c && IntStream.range(0, n).allMatch(i -> ++c[0][sc.nextInt()] > 0)
                && IntStream.range(0, k).allMatch(it -> new int[1024] instanceof int[] nc && new int[1] instanceof int[] idx
                        && IntStream.range(0, 1024).allMatch(v -> c[0][v] == 0 || (nc[v ^ x] += (c[0][v] + 1 - (idx[0] & 1)) / 2) + (nc[v] += c[0][v] - (c[0][v] + 1 - (idx[0] & 1)) / 2) + (idx[0] += c[0][v]) >= 0)
                        && (c[0] = nc) != null)
                ? IntStream.range(0, 1024).filter(v -> c[0][v] > 0).max().getAsInt() + " " + IntStream.range(0, 1024).filter(v -> c[0][v] > 0).min().getAsInt() : "");
    }
}
