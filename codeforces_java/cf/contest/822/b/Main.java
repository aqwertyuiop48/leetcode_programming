import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && sc.next() instanceof String s && sc.next() instanceof String t
                && (Integer) IntStream.rangeClosed(0, m - n).boxed().min(Comparator.comparingInt(p -> (int) IntStream.range(0, n).filter(i -> s.charAt(i) != t.charAt(p + i)).count())).get() instanceof Integer b
                && IntStream.range(0, n).filter(i -> s.charAt(i) != t.charAt(b + i)).map(i -> i + 1).boxed().collect(Collectors.toList()) instanceof List<Integer> l
                ? l.size() + "\n" + l.stream().map(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
