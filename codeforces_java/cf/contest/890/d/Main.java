import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && Integer.valueOf(t[0]) instanceof Integer n
                && new int[26] instanceof int[] nx && new int[26] instanceof int[] pv && new boolean[26] instanceof boolean[] pr
                && IntStream.range(0, 26).filter(i -> (nx[i] = -1) + (pv[i] = -1) < 0).count() == 26
                && IntStream.rangeClosed(1, n).map(i -> IntStream.range(0, t[i].length()).map(j -> (pr[t[i].charAt(j) - 97] = true) && j + 1 < t[i].length() && Integer.valueOf(t[i].charAt(j) - 97) instanceof Integer c && Integer.valueOf(t[i].charAt(j + 1) - 97) instanceof Integer d
                        ? (((nx[c] != -1 && nx[c] != d) || (pv[d] != -1 && pv[d] != c)) ? 1 : 0) + ((nx[c] = d) + (pv[d] = c) >= 0 ? 0 : 0) : 0).sum()).sum() == 0
                && IntStream.range(0, 26).filter(c -> pr[c] && pv[c] == -1).mapToObj(c -> Stream.iterate(c, x -> x != -1, x -> nx[x]).map(x -> String.valueOf((char) (97 + x))).collect(Collectors.joining())).sorted().toList() instanceof List<String> L
                && L.stream().mapToInt(String::length).sum() == IntStream.range(0, 26).filter(c -> pr[c]).count()
                ? String.join("", L) : "NO");
    }
}
