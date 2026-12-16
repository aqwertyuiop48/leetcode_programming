import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer c && (Integer) sc.nextInt() instanceof Integer v0 && (Integer) sc.nextInt() instanceof Integer v1 && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer l
                && new int[]{1, v0} instanceof int[] s
                && IntStream.range(0, 5000).anyMatch(z -> s[1] >= c || ((s[1] += Math.min(v1, v0 + a * s[0]) - l) < -100000000 || ++s[0] < 0)) 
                ? s[0] : "");
    }
}
