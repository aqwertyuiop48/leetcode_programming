import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && new long[]{sc.nextInt(), sc.nextInt(), sc.nextInt(), 0, 0} instanceof long[] c && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, m).mapToObj(i -> new long[]{sc.nextInt(), sc.next().equals("USB") ? 0 : 1}).sorted(Comparator.comparingLong(x -> x[0])).toList() instanceof List<long[]> L
                && L.stream().allMatch(x -> (c[(int) x[1]] > 0 ? c[(int) x[1]]-- : c[2] > 0 ? c[2]-- : -1) < 0 || (c[3]++ + (c[4] += x[0])) >= 0)
                ? c[3] + " " + c[4] : "");
    }
}
