import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && IntStream.range(1, n).boxed().sorted(Comparator.comparingInt(i -> -a[i])).mapToInt(i -> i).toArray() instanceof int[] ord && new int[n] instanceof int[] q && new int[]{1, 0} instanceof int[] p && new ArrayList<String>() instanceof ArrayList<String> out
                && IntStream.range(0, n).allMatch(i -> i >= p[0] || IntStream.range(0, a[q[i]]).allMatch(z -> p[1] < n - 1 && out.add((q[i] + 1) + " " + (ord[p[1]] + 1)) && (q[p[0]++] = ord[p[1]++]) >= 0) || true)
                && p[1] == n - 1
                ? out.size() + "\n" + String.join("\n", out) : "-1");
    }
}
