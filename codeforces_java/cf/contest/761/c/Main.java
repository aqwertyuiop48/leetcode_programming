import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next() instanceof String s ? IntStream.range(0, 3).map(t -> IntStream.range(0, m).filter(j -> t == 0 ? Character.isDigit(s.charAt(j)) : t == 1 ? Character.isLowerCase(s.charAt(j)) : "#*&".indexOf(s.charAt(j)) >= 0)
                        .map(j -> Math.min(j, m - j)).min().orElse(1000000)).toArray() : null).toArray(int[][]::new) instanceof int[][] c
                ? IntStream.range(0, n * n * n).filter(z -> z / (n * n) != z / n % n && z / n % n != z % n && z / (n * n) != z % n).map(z -> c[z / (n * n)][0] + c[z / n % n][1] + c[z % n][2]).min().getAsInt() : "");
    }
}
