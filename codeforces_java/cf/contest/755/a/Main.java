import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n
                ? IntStream.rangeClosed(1, 1000).filter(m -> !BigInteger.valueOf((long) n * m + 1).isProbablePrime(30)).findFirst().getAsInt() : "");
    }
}
