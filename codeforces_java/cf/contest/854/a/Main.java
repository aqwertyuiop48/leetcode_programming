import java.math.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n && (Integer) IntStream.rangeClosed(1, (n - 1) / 2).map(i -> (n - 1) / 2 + 1 - i).filter(g -> BigInteger.valueOf(g).gcd(BigInteger.valueOf(n)).intValue() == 1).findFirst().getAsInt() instanceof Integer a ? a + " " + (n - a) : "");
    }
}
