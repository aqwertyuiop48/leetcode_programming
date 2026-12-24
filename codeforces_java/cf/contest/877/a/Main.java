import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()) instanceof String s && Stream.of("Danil", "Olya", "Slava", "Ann", "Nikita").mapToInt(t -> (s.length() - s.replace(t, "").length()) / t.length()).sum() == 1 ? "YES" : "NO");
    }
}
