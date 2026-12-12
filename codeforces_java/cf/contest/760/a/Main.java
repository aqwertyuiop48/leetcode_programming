import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer m && (Integer) sc.nextInt() instanceof Integer d
                ? (new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}[m - 1] + d - 1 + 6) / 7 : "");
    }
}
