import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && new StringBuilder(sc.next()).reverse().toString() instanceof String s && (Integer) sc.nextInt() instanceof Integer k
                && new int[2] instanceof int[] z && IntStream.range(0, s.length()).allMatch(i -> z[0] == k || (s.charAt(i) == '0' ? ++z[0] : ++z[1]) > 0)
                ? (z[0] == k ? z[1] : s.length() - 1) : "");
    }
}
