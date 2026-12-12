import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String s && (Integer) (s.chars().map(c -> c - 48).sum() % 3) instanceof Integer rem
                && new BiFunction[1] instanceof BiFunction[] G
                && (G[0] = (Object need, Object cnt) -> IntStream.iterate(s.length() - 1, i -> i >= 0, i -> i - 1).filter(i -> (s.charAt(i) - 48) % 3 == (Integer) need).limit((Integer) cnt).boxed().collect(Collectors.toSet())) != null
                && IntStream.of(1, 2).mapToObj(cs -> rem == 0 ? null : (Set<Integer>) G[0].apply(cs == 1 ? rem : (3 - rem) % 3, cs) instanceof Set<Integer> d && d.size() == cs
                        ? IntStream.range(0, s.length()).filter(i -> !d.contains(i)).mapToObj(i -> "" + s.charAt(i)).collect(Collectors.joining()) : null)
                        .collect(Collectors.toCollection(ArrayList::new)) instanceof ArrayList<String> cands && (rem != 0 || cands.add(s))
                        && cands.stream().filter(Objects::nonNull).filter(x -> !x.isEmpty()).map(x -> x.replaceFirst("^0+", "")).map(x -> x.isEmpty() ? "0" : x).filter(x -> !x.isEmpty())
                        .max(Comparator.comparingInt(String::length)) instanceof Optional<String> best
                ? (rem == 0 ? s : best.orElse("-1")) : "");
    }
}
