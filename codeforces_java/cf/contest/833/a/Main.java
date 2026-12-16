import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n
                ? IntStream.range(0, n).mapToObj(i -> (Long) Long.parseLong(w[1 + 2 * i]) instanceof Long a && (Long) Long.parseLong(w[2 + 2 * i]) instanceof Long b
                        && (Long) Math.round(Math.cbrt(a * b)) instanceof Long c && c * c * c == a * b && a % c == 0 && b % c == 0 ? "Yes" : "No").collect(Collectors.joining("\n")) : "");
    }
}
