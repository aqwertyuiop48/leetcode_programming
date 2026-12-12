import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s && "8xx3694705" instanceof String m
                ? (IntStream.range(0, s.length()).allMatch(i -> m.charAt(s.charAt(i) - '0') == s.charAt(s.length() - 1 - i)) ? "Yes" : "No") : "");
    }
}
