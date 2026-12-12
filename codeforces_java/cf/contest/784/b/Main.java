import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(Integer.toHexString(new Scanner(System.in).nextInt()).toUpperCase() instanceof String h
                ? h.chars().map(c -> "0469ad".indexOf(Character.toLowerCase(c)) >= 0 ? 1 : "8b".indexOf(Character.toLowerCase(c)) >= 0 ? 2 : 0).sum() : "");
    }
}
