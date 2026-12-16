import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                ? IntStream.range(0, n).mapToObj(i -> "" + "aabb".charAt(i % 4)).collect(Collectors.joining()) + "\n" : "");
    }
}
