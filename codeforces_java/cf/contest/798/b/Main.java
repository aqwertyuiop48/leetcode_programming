import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
                && (Integer) Integer.parseInt(tk[0]) instanceof Integer n
                && (Integer) tk[1].length() instanceof Integer L
                && (Integer) IntStream.range(0, L).map(r -> (tk[1].substring(r) + tk[1].substring(0, r)) instanceof String tg
                        ? IntStream.rangeClosed(1, n).map(j -> IntStream.range(0, L).filter(t -> (tk[j].substring(t) + tk[j].substring(0, t)).equals(tg)).findFirst().orElse(1000000)).sum()
                        : 0).min().orElse(1000000) instanceof Integer best
                ? (best >= 1000000 ? -1 : best) : "");
    }
}
