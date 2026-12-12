import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Long) Long.parseLong(t[0]) instanceof Long n && (Integer) Integer.parseInt(t[1]) instanceof Integer q
                && (Long) ((n + 1) / 2) instanceof Long root && new long[1] instanceof long[] v && new int[]{2} instanceof int[] p
                ? IntStream.range(0, q).mapToObj(qi -> (Long) (v[0] = Long.parseLong(t[p[0]++])) instanceof Long z && t[p[0]++] instanceof String cmd
                        && cmd.chars().allMatch(ch -> (Long) Long.lowestOneBit(v[0]) instanceof Long b
                                && (ch == 'U' ? (v[0] == root ? 0 : (v[0] += (v[0] & (2 * b)) != 0 ? -b : b)) : b == 1 ? 0 : (v[0] += ch == 'L' ? -b / 2 : b / 2)) >= 0)
                        ? v[0] + "\n" : "").collect(Collectors.joining()) : "");
    }
}
