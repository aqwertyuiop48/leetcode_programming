import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long k && (Long) (n / 2 / (k + 1)) instanceof Long d
                ? d + " " + d * k + " " + (n - d - d * k) : "");
    }
}
