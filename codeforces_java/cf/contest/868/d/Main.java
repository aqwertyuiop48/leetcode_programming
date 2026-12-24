import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t
            && Integer.valueOf(t[0]) instanceof Integer n
            && Integer.valueOf(t[n + 1]) instanceof Integer m
            && ((Function<String, HashSet<String>>) (x -> IntStream.range(0, x.length()).boxed().flatMap(i -> IntStream.rangeClosed(i + 1, Math.min(x.length(), i + 10)).mapToObj(j -> x.substring(i, j))).collect(Collectors.toCollection(HashSet::new)))) instanceof Function<String, HashSet<String>> subs
            && new ArrayList<HashSet<String>>() instanceof ArrayList<HashSet<String>> sets
            && new ArrayList<String>() instanceof ArrayList<String> pre
            && new ArrayList<String>() instanceof ArrayList<String> suf
            && IntStream.range(0, n).filter(i -> sets.add(subs.apply(t[1 + i])) && pre.add(t[1 + i].substring(0, Math.min(10, t[1 + i].length()))) && suf.add(t[1 + i].substring(Math.max(0, t[1 + i].length() - 10)))).count() >= 0
            ? IntStream.range(0, m).mapToObj(i -> Integer.valueOf(Integer.parseInt(t[n + 2 + 2 * i]) - 1) instanceof Integer a
                && Integer.valueOf(Integer.parseInt(t[n + 3 + 2 * i]) - 1) instanceof Integer b
                && new HashSet<String>(sets.get(a)) instanceof HashSet<String> u
                && u.addAll(sets.get(b)) | u.addAll(subs.apply(suf.get(a) + pre.get(b))) | true
                && sets.add(u) && pre.add((pre.get(a) + pre.get(b)).substring(0, Math.min(10, (pre.get(a) + pre.get(b)).length())))
                && suf.add((suf.get(a) + suf.get(b)).substring(Math.max(0, (suf.get(a) + suf.get(b)).length() - 10)))
                ? String.valueOf(IntStream.rangeClosed(1, 10).filter(k -> u.stream().filter(s -> s.length() == k).count() == (1L << k)).max().orElse(0)) : "").collect(Collectors.joining("\n"))
            : "");
    }
}
