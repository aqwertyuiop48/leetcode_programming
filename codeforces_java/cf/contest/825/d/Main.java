import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s && sc.next() instanceof String t && (Integer) t.length() instanceof Integer m
                && s.toCharArray() instanceof char[] a && new int[26] instanceof int[] have && new int[]{0} instanceof int[] p
                && IntStream.range(0, a.length).allMatch(i -> a[i] == '?' || ++have[a[i] - 'a'] > 0)
                && IntStream.range(0, a.length).allMatch(i -> a[i] != '?' || IntStream.range(0, a.length + 2).anyMatch(z -> !(have[t.charAt(p[0] % m) - 'a'] > 0 && --have[t.charAt(p[0] % m) - 'a'] >= 0 && ++p[0] > 0))
                        && (a[i] = t.charAt(p[0]++ % m)) > 0)
                ? new String(a) : "");
    }
}
