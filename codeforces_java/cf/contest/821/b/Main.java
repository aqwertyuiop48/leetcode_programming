import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long m && (Long) sc.nextLong() instanceof Long b
                ? LongStream.rangeClosed(0, b).map(y -> (Long) (m * (b - y)) instanceof Long x ? (x + 1) * (y + 1) * (x + y) / 2 : 0).max().getAsLong() : "");
    }
}
