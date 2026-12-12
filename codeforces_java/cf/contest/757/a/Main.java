import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s
                ? "Bulbasaur".chars().distinct().map(c -> (int) (s.chars().filter(x -> x == c).count() / "Bulbasaur".chars().filter(x -> x == c).count())).min().getAsInt() : "");
    }
}
