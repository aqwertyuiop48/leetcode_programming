import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s && new int[]{97} instanceof int[] nx
                && s.chars().allMatch(c -> c < nx[0] || c == nx[0]++) ? "YES" : "NO");
    }
}
