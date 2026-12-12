import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer k
                && IntStream.range(0, k).map(i -> Integer.parseInt(t[2 + i]) - n).distinct().toArray() instanceof int[] d
                && new int[2001] instanceof int[] dist && new int[2001] instanceof int[] qu && new int[]{0, 0} instanceof int[] qp
                && IntStream.of(0).peek(z -> Arrays.fill(dist, -1)).sum() == 0 && (dist[1000] = 0) == 0 && (qu[qp[1]++] = 1000) > 0
                && IntStream.iterate(0, z -> qp[0] < qp[1], z -> z).allMatch(z -> (Integer) qu[qp[0]++] instanceof Integer u
                        && Arrays.stream(d).map(x -> u + x).filter(v -> v >= 0 && v <= 2000 && dist[v] < 0).allMatch(v -> (dist[v] = dist[u] + 1) > 0 && (qu[qp[1]++] = v) >= 0))
                ? (Arrays.stream(d).anyMatch(x -> x == 0) ? 1 : Arrays.stream(d).filter(x -> dist[1000 - x] > 0).map(x -> dist[1000 - x] + 1).min().orElse(-1)) : "");
    }
}
