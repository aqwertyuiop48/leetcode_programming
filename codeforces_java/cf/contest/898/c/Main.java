import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t
            && new int[]{1} instanceof int[] p
            && new LinkedHashMap<String, List<String>>() instanceof LinkedHashMap<String, List<String>> mp
            && IntStream.range(0, Integer.parseInt(t[0])).allMatch(i ->
                mp.computeIfAbsent(t[p[0]], q -> new ArrayList<>()).addAll(Arrays.asList(t).subList(p[0] + 2, p[0] + 2 + Integer.parseInt(t[p[0] + 1])))
                && (p[0] += 2 + Integer.parseInt(t[p[0] + 1])) > 0)
            && mp.keySet().toArray(new String[0]) instanceof String[] ks
            ? ks.length + "\n" + IntStream.range(0, ks.length).mapToObj(i -> ks[ks.length - 1 - i]).map(nm ->
                mp.get(nm).stream().distinct().toList() instanceof List<String> d
                && d.stream().filter(s -> d.stream().noneMatch(u -> u.length() > s.length() && u.endsWith(s))).toList() instanceof List<String> r
                ? nm + " " + r.size() + " " + String.join(" ", r) : "").collect(Collectors.joining("\n"))
            : "");
    }
}
