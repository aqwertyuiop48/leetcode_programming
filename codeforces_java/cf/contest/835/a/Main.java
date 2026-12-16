import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer s && (Integer) sc.nextInt() instanceof Integer v1
                && (Integer) sc.nextInt() instanceof Integer v2 && (Integer) sc.nextInt() instanceof Integer t1 && (Integer) sc.nextInt() instanceof Integer t2
                && (Integer) (s * v1 + 2 * t1) instanceof Integer a && (Integer) (s * v2 + 2 * t2) instanceof Integer b
                ? (a < b ? "First" : a > b ? "Second" : "Friendship") : "");
    }
}
