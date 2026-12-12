import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                && IntStream.range(0, n).mapToObj(i -> "A" + (char) ('a' + i / 26) + (char) ('a' + i % 26)).toArray(String[]::new) instanceof String[] nm
                && IntStream.rangeClosed(0, n - k).allMatch(i -> sc.next().equals("YES") || (nm[i + k - 1] = nm[i]) != null)
                ? String.join(" ", nm) : "");
    }
}
