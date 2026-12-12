import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m && (Integer) sc.nextInt() instanceof Integer z
                ? z / (n / BigInteger.valueOf(n).gcd(BigInteger.valueOf(m)).intValue() * m) : "");
    }
}
