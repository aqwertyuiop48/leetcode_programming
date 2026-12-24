import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk && (Integer) Integer.parseInt(tk[0]) instanceof Integer n && (Integer) Integer.parseInt(tk[1]) instanceof Integer m
                && new HashMap<String, Integer>() instanceof HashMap<String, Integer> cnt && IntStream.range(0, n).allMatch(i -> cnt.merge(tk[2 + i], 1, Integer::sum) > 0)
                && new String[]{"", "a", "b", "c", "d", "e"} instanceof String[] ch
                ? IntStream.range(0, m).mapToObj(q -> tk[2 + n + q].split("\\?", -1) instanceof String[] parts
                        ? String.valueOf(IntStream.range(0, parts.length - 1).boxed().reduce(List.of(parts[0]), (lst, i) -> lst.stream().flatMap(s -> Arrays.stream(ch).map(c -> s + c + parts[i + 1])).toList(), (u, v) -> u).stream().distinct().mapToInt(s -> cnt.getOrDefault(s, 0)).sum()) : "").collect(Collectors.joining("\n")) : "");
    }
}
