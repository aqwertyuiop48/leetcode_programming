import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && sc.next() instanceof String s
                ? (k == 0 ? s.replace('?', 'Y').indexOf('N') < 0 : IntStream.rangeClosed(0, n - k).anyMatch(i -> IntStream.range(i, i + k).allMatch(j -> s.charAt(j) != 'Y')
                        && IntStream.range(0, n).mapToObj(j -> j >= i && j < i + k ? "N" : s.charAt(j) == '?' ? "Y" : String.valueOf(s.charAt(j))).collect(Collectors.joining()) instanceof String r
                        && Arrays.stream(r.split("Y")).mapToInt(String::length).max().orElse(0) == k)) ? "YES" : "NO" : "");
    }
}
