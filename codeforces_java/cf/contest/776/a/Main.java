import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && new String[]{sc.next(), sc.next()} instanceof String[] p && new StringBuilder(p[0] + " " + p[1]) instanceof StringBuilder sb
                && IntStream.range(0, sc.nextInt()).allMatch(i -> sc.next() instanceof String a && sc.next() instanceof String b && (p[0].equals(a) ? (p[0] = b) : (p[1] = b)) != null && sb.append("\n" + p[0] + " " + p[1]) != null)
                ? sb : "");
    }
}
