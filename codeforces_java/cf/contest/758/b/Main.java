import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s && new char[4] instanceof char[] col
                && IntStream.range(0, s.length()).allMatch(i -> s.charAt(i) == '!' || (col[i % 4] = s.charAt(i)) > 0)
                ? "RBYG".chars().mapToObj(c -> String.valueOf(IntStream.range(0, s.length()).filter(i -> s.charAt(i) == '!' && col[i % 4] == c).count())).collect(Collectors.joining(" ")) : "");
    }
}
