import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n
                && (Long) Long.parseLong("1" + "0".repeat(String.valueOf(n).length() - 1)) instanceof Long p
                ? (n / p + 1) * p - n : "");
    }
}
