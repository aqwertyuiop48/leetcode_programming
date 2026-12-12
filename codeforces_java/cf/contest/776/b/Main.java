import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n
                ? (n <= 2 ? 1 : 2) + "\n" + IntStream.rangeClosed(2, n + 1).mapToObj(x -> BigInteger.valueOf(x).isProbablePrime(30) ? "1" : "2").collect(Collectors.joining(" ")) : "");
    }
}
