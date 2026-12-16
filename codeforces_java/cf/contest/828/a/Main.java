import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b
                && new int[]{a, b, 0, 0} instanceof int[] h
                && IntStream.range(0, n).allMatch(i -> sc.nextInt() == 1 ? (h[0] > 0 ? --h[0] >= 0 : h[1] > 0 ? (--h[1] >= 0 & ++h[2] > 0) : h[2] > 0 ? --h[2] >= 0 : ++h[3] > 0) : (h[1] > 0 ? --h[1] >= 0 : (h[3] += 2) > 0))
                ? h[3] : "");
    }
}
