import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && IntStream.range(0, n).mapToObj(i -> sc.next()).toArray(String[]::new) instanceof String[] g
                && (Long) Arrays.stream(g).flatMapToInt(String::chars).filter(c -> c == 'B').count() instanceof Long cnt
                ? cnt == 0 ? 1 : (Integer) (Math.max(IntStream.range(0, n).filter(i -> g[i].indexOf('B') >= 0).max().getAsInt() - IntStream.range(0, n).filter(i -> g[i].indexOf('B') >= 0).min().getAsInt(),
                        Arrays.stream(g).filter(r -> r.indexOf('B') >= 0).mapToInt(r -> r.lastIndexOf('B')).max().getAsInt() - Arrays.stream(g).filter(r -> r.indexOf('B') >= 0).mapToInt(r -> r.indexOf('B')).min().getAsInt()) + 1) instanceof Integer side
                ? side > Math.min(n, m) ? (Object) (-1) : (Object) (side * side - cnt) : "" : "");
    }
}
