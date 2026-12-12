import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && new BigInteger(sc.next()) instanceof BigInteger n && sc.next() instanceof String k && new BigInteger[k.length() + 1] instanceof BigInteger[] dp && (dp[0] = BigInteger.ZERO) != null
                && IntStream.rangeClosed(1, k.length()).allMatch(i -> (dp[i] = IntStream.range(Math.max(0, i - 10), i).filter(j -> dp[j] != null && (k.charAt(j) != '0' || j == i - 1) && new BigInteger(k.substring(j, i)).compareTo(n) < 0)
                        .mapToObj(j -> dp[j].multiply(n).add(new BigInteger(k.substring(j, i)))).min(Comparator.naturalOrder()).orElse(null)) != null || true)
                ? dp[k.length()] : "");
    }
}
