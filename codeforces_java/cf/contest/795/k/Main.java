import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.nextInt() > 0 && sc.next() instanceof String s && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, s.length()).filter(i -> i == 0 || s.charAt(i) != s.charAt(i - 1)).allMatch(i -> (Integer) (int) IntStream.range(i, s.length()).takeWhile(j -> s.charAt(j) == s.charAt(i)).count() instanceof Integer len
                        && sb.append(String.valueOf(s.charAt(i)).repeat("aeiouy".indexOf(s.charAt(i)) < 0 ? len : (s.charAt(i) == 'e' || s.charAt(i) == 'o') && len == 2 ? 2 : 1)) != null)
                ? sb : "");
    }
}
