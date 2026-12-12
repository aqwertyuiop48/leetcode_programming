import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next()).collect(Collectors.toSet()) instanceof Set<String> s
                && (Integer) (int) IntStream.range(0, m).mapToObj(i -> sc.next()).filter(s::contains).count() instanceof Integer c
                ? n - c + (c + 1) / 2 > m - c + c / 2 ? "YES" : "NO" : "");
    }
}
