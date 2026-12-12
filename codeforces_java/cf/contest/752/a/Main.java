import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.nextInt() > 0 && (Integer) sc.nextInt() instanceof Integer m && (Integer) (sc.nextInt() - 1) instanceof Integer k
                ? (k / (2 * m) + 1) + " " + (k % (2 * m) / 2 + 1) + " " + (k % 2 == 0 ? "L" : "R") : "");
    }
}
