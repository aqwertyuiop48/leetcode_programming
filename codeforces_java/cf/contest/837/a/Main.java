import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.nextLine() instanceof String z0 && sc.nextLine() instanceof String s
                ? Arrays.stream(s.split(" ")).mapToInt(w -> (int) w.chars().filter(Character::isUpperCase).count()).max().getAsInt() : "");
    }
}
