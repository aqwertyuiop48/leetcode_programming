import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String a && sc.next() instanceof String b
                ? a.equals(b) ? -1 : Math.max(a.length(), b.length()) : "");
    }
}
