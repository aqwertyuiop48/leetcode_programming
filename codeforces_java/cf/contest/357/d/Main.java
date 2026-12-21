



import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t
            && Long.valueOf(Long.parseLong(t[0])) instanceof Long n && t[2] instanceof String A && t[3] instanceof String B
            && Integer.valueOf(java.math.BigInteger.valueOf(A.length()).gcd(java.math.BigInteger.valueOf(B.length())).intValue()) instanceof Integer g
            && new int[26 * g] instanceof int[] ca
            && IntStream.range(0, A.length()).allMatch(i -> ++ca[(i % g) * 26 + A.charAt(i) - 'a'] > 0)
            && Long.valueOf(IntStream.range(0, B.length()).mapToLong(j -> ca[(j % g) * 26 + B.charAt(j) - 'a']).sum()) instanceof Long eq
            ? n * A.length() - eq * (n / (B.length() / g)) : "");
    }
}
