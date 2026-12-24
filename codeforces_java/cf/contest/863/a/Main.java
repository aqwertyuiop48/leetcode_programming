import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in).next().replaceAll("0+$", "") instanceof String s && new StringBuilder(s).reverse().toString().equals(s) ? "YES" : "NO");
    }
}
