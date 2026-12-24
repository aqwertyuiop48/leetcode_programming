import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && Integer.valueOf(sc.nextInt()) instanceof Integer n && sc.next() instanceof String s
                ? (IntStream.range(0, n - 1).map(i -> s.charAt(i) == 'S' && s.charAt(i + 1) == 'F' ? 1 : s.charAt(i) == 'F' && s.charAt(i + 1) == 'S' ? -1 : 0).sum() > 0 ? "YES" : "NO") : "");
    }
}
