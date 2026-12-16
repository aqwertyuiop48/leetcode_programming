import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s && new int[1] instanceof int[] p ? s.chars().filter(ch -> p[0] < 5 && ch == "heidi".charAt(p[0]) && ++p[0] > 0).count() >= 0 && p[0] == 5 ? "YES" : "NO" : "");
    }
}
