import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && t[0].toCharArray() instanceof char[] s && t[1].toCharArray() instanceof char[] p
                && new int[s.length] instanceof int[] when && IntStream.range(0, s.length).allMatch(i -> (when[Integer.parseInt(t[2 + i]) - 1] = i) >= 0)
                && new int[]{0, s.length - p.length} instanceof int[] lr
                && IntStream.range(0, 40).takeWhile(z -> lr[0] < lr[1]).allMatch(z -> (Integer) ((lr[0] + lr[1] + 1) / 2) instanceof Integer mid && new int[]{0} instanceof int[] q
                        && IntStream.range(0, s.length).allMatch(i -> q[0] == p.length || when[i] < mid || s[i] != p[q[0]] || ++q[0] > 0) && (q[0] == p.length ? (lr[0] = mid) : (lr[1] = mid - 1)) >= 0)
                ? lr[0] : "");
    }
}
