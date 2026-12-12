import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long a && (Long) sc.nextLong() instanceof Long h && (Long) sc.nextLong() instanceof Long w
                && (Long) BigInteger.valueOf(h + a).gcd(BigInteger.valueOf(w + a)).longValue() instanceof Long g && (Long) (g / a) instanceof Long s
                ? a > h || a > w || s == 0 ? "-1" : String.format("%.10f", (double) g / s - a) : "");
    }
}
