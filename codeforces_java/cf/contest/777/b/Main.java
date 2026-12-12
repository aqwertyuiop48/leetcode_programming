import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next().chars().sorted().toArray() instanceof int[] s && sc.next().chars().sorted().toArray() instanceof int[] m
                && new int[]{0, 0} instanceof int[] p && new int[]{0, 0} instanceof int[] c
                && Arrays.stream(m).allMatch(x -> (p[0] < n && x >= s[p[0]] ? ++p[0] + ++c[0] : 0) >= 0 && (p[1] < n && x > s[p[1]] ? ++p[1] + ++c[1] : 0) >= 0)
                ? (n - c[0]) + "\n" + c[1] : "");
    }
}
