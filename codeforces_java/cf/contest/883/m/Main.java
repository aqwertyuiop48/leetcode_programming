import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, 4).map(i -> sc.nextInt()).toArray() instanceof int[] v
                ? 2 * ((v[0] == v[2] ? 2 : Math.abs(v[0] - v[2]) + 1) + (v[1] == v[3] ? 2 : Math.abs(v[1] - v[3]) + 1)) : "");
    }
}
