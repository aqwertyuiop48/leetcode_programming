
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long l && (Long) sc.nextLong() instanceof Long r
                && (Integer) (63 - Long.numberOfLeadingZeros(n)) instanceof Integer h
                ? LongStream.rangeClosed(l, r).filter(p -> (n >> (h - Long.numberOfTrailingZeros(p)) & 1) == 1).count() : "");
    }
}
