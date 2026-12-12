import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk && tk[0] instanceof String s && tk[1] instanceof String g
                && (Integer) s.length() instanceof Integer n && s.chars().sorted().limit((n + 1) / 2).toArray() instanceof int[] A
                && g.chars().boxed().sorted(Comparator.reverseOrder()).limit(n / 2).mapToInt(c -> c).toArray() instanceof int[] Bb
                && new char[n] instanceof char[] res && new int[]{0, A.length - 1, 0, Bb.length - 1, 0, n - 1} instanceof int[] p
                && IntStream.range(0, n).allMatch(turn -> turn % 2 == 0
                        ? (p[3] < p[2] || A[p[0]] < Bb[p[2]] ? (res[p[4]++] = (char) A[p[0]++]) > 0 : (res[p[5]--] = (char) A[p[1]--]) > 0)
                        : (p[1] < p[0] || Bb[p[2]] > A[p[0]] ? (res[p[4]++] = (char) Bb[p[2]++]) > 0 : (res[p[5]--] = (char) Bb[p[3]--]) > 0))
                ? new String(res) : "");
    }
}
