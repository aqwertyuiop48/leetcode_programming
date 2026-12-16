import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m && BigInteger.valueOf(1000000007) instanceof BigInteger p
                ? BigInteger.valueOf(2).modPow(BigInteger.valueOf(m), p).multiply(BigInteger.valueOf(n + 1 - m)).multiply(BigInteger.valueOf(n + 1).modPow(BigInteger.valueOf(m - 1), p)).mod(p) : "");
    }
}
