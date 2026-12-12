import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.iterate(n - 1, i -> i >= 1, i -> i - 1).allMatch(i -> t[i + 1] instanceof String nx && t[i] instanceof String cur
                        && (Integer) IntStream.range(0, Math.min(cur.length(), nx.length())).filter(j -> cur.charAt(j) != nx.charAt(j)).findFirst().orElse(-1) instanceof Integer j
                        && (t[i] = j < 0 ? cur.substring(0, Math.min(cur.length(), nx.length())) : cur.charAt(j) < nx.charAt(j) ? cur : cur.substring(0, j)) != null)
                ? String.join("\n", Arrays.copyOfRange(t, 1, n + 1)) : "");
    }
}
