import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                ? Arrays.stream(s.split("0", -1)).map(g -> "" + g.length()).collect(Collectors.joining()) : "");
    }
}
