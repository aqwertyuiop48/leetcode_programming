import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b
                ? IntStream.rangeClosed(1, 10).filter(y -> a * Math.pow(3, y) > b * Math.pow(2, y)).findFirst().getAsInt() : "");
    }
}
