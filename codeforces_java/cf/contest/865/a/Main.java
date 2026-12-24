import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Integer.valueOf(new Scanner(System.in).nextInt()) instanceof Integer a
                ? (a == 1 ? "1 1\n1" : (2 * (a - 1)) + " 2\n1 2") : "");
    }
}
