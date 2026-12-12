import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n ? n % 2 == 1 ? "7" + "1".repeat((n - 3) / 2) : "1".repeat(n / 2) : "");
    }
}
