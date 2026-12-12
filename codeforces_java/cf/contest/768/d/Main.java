import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer k && (Integer) sc.nextInt() instanceof Integer q
                && new double[][]{new double[k + 1]} instanceof double[][] dp && (dp[0][0] = 1) > 0 && new ArrayList<Double>() instanceof ArrayList<Double> pk && pk.add(k == 0 ? 1.0 : 0.0)
                && Stream.iterate(0, z -> pk.get(pk.size() - 1) < 0.5, z -> z).allMatch(z -> new double[k + 1] instanceof double[] nd
                        && IntStream.rangeClosed(1, k).allMatch(j -> (nd[j] = dp[0][j] * j / k + dp[0][j - 1] * (k - j + 1) / k) >= 0) && (dp[0] = nd) != null && pk.add(nd[k]))
                ? IntStream.range(0, q).mapToObj(i -> (Integer) sc.nextInt() instanceof Integer p ? String.valueOf(IntStream.range(0, pk.size()).filter(d -> pk.get(d) >= (p - 1e-7) / 2000).findFirst().getAsInt()) : "").collect(Collectors.joining("\n")) : "");
    }
}
