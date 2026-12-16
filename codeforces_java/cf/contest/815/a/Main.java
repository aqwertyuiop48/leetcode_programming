import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Boolean) (n <= m) instanceof Boolean rf
                && new int[n] instanceof int[] rr && new int[m] instanceof int[] cc
                && (rf ? IntStream.range(0, n).allMatch(i -> (rr[i] = IntStream.range(0, m).map(j -> o[2 + i * m + j]).min().getAsInt()) >= 0)
                        : IntStream.range(0, m).allMatch(j -> (cc[j] = IntStream.range(0, n).map(i -> o[2 + i * m + j]).min().getAsInt()) >= 0))
                && (rf ? IntStream.range(0, m).allMatch(j -> (cc[j] = IntStream.range(0, n).map(i -> o[2 + i * m + j] - rr[i]).min().getAsInt()) >= 0)
                        : IntStream.range(0, n).allMatch(i -> (rr[i] = IntStream.range(0, m).map(j -> o[2 + i * m + j] - cc[j]).min().getAsInt()) >= 0))
                ? IntStream.range(0, n * m).allMatch(x -> o[2 + x] == rr[x / m] + cc[x % m])
                        ? IntStream.of(IntStream.of(rr).sum() + IntStream.of(cc).sum()).mapToObj(String::valueOf).collect(Collectors.joining()) + "\n"
                                + Stream.concat(IntStream.range(0, n).boxed().flatMap(i -> Collections.nCopies(rr[i], "row " + (i + 1)).stream()),
                                        IntStream.range(0, m).boxed().flatMap(j -> Collections.nCopies(cc[j], "col " + (j + 1)).stream())).collect(Collectors.joining("\n"))
                        : "-1" : "");
    }
}
