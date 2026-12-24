import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                ? Arrays.stream(s.split("[A-Z]+")).mapToLong(t -> t.chars().distinct().count()).max().orElse(0) : "");
    }
}
