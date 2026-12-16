import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s1 && sc.next() instanceof String s2 && sc.next() instanceof String t
                ? t.chars().mapToObj(c -> String.valueOf((char) (c >= 'a' && c <= 'z' ? s2.charAt(s1.indexOf(c)) : c >= 'A' && c <= 'Z' ? Character.toUpperCase(s2.charAt(s1.indexOf(c + 32))) : c))).collect(Collectors.joining()) : "");
    }
}
