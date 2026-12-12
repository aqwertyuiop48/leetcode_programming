import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer k && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b
                ? a / k + b / k == 0 || a % k > 0 && b / k == 0 || b % k > 0 && a / k == 0 ? -1 : a / k + b / k : "");
    }
}
