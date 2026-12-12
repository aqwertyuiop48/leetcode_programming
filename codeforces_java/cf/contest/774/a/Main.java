import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long c1 && (Long) sc.nextLong() instanceof Long c2 && (Long) sc.next().chars().filter(c -> c == '1').count() instanceof Long ad
                ? LongStream.rangeClosed(1, ad).map(g -> g * c1 + c2 * ((n % g) * (n / g) * (n / g) + (g - n % g) * (n / g - 1) * (n / g - 1))).min().getAsLong() : "");
    }
}
