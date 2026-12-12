import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new HashMap<Long, Integer>(Map.of(0L, 0)) instanceof HashMap<Long, Integer> prefa
                && new HashMap<Long, Integer>(Map.of(0L, 0)) instanceof HashMap<Long, Integer> prefb
                && new HashMap<Long, Integer>(Map.of(0L, 0)) instanceof HashMap<Long, Integer> prefab
                && new long[3] instanceof long[] sm
                && new ArrayList<HashMap<Long, Integer>>(List.of(new HashMap<Long, Integer>(Map.of(0L, 0)))) instanceof ArrayList<HashMap<Long, Integer>> D
                && IntStream.range(0, n).allMatch(i -> (sm[0] += o[1 + i]) > Long.MIN_VALUE && (sm[1] += o[1 + n + i]) > Long.MIN_VALUE && (sm[2] += o[1 + i] + (long) o[1 + n + i]) > Long.MIN_VALUE
                        && (!prefa.containsKey(sm[0]) || new HashMap<Long, Integer>(D.get(0)) instanceof HashMap<Long, Integer> copy && (Integer) prefa.get(sm[0]) instanceof Integer pa
                                && D.get(0).entrySet().stream().allMatch(t -> pa < (int) (t.getKey() >> 20)
                                        || copy.merge((long) (i + 1) << 20 | (t.getKey() & 1048575), t.getValue() + 1, Math::max) != null && copy.remove(t.getKey()) != null)
                                && D.set(0, copy) != null)
                        && (!prefb.containsKey(sm[1]) || new HashMap<Long, Integer>(D.get(0)) instanceof HashMap<Long, Integer> copy && (Integer) prefb.get(sm[1]) instanceof Integer pb
                                && D.get(0).entrySet().stream().allMatch(t -> pb < (int) (t.getKey() & 1048575)
                                        || copy.merge((t.getKey() >> 20) << 20 | (i + 1), t.getValue() + 1, Math::max) != null && copy.remove(t.getKey()) != null)
                                && D.set(0, copy) != null)
                        && (!prefab.containsKey(sm[2]) || new HashMap<Long, Integer>(D.get(0)) instanceof HashMap<Long, Integer> copy && (Integer) prefab.get(sm[2]) instanceof Integer pab
                                && D.get(0).entrySet().stream().allMatch(t -> pab < (int) (t.getKey() >> 20) || pab < (int) (t.getKey() & 1048575)
                                        || copy.merge((long) (i + 1) << 20 | (i + 1), t.getValue() + 1, Math::max) != null)
                                && D.set(0, copy) != null)
                        && (Integer) D.get(0).values().stream().mapToInt(v -> v).max().getAsInt() instanceof Integer mx
                        && D.set(0, D.get(0).entrySet().stream().filter(t -> t.getValue() > mx - 2).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x, y) -> x, HashMap::new))) != null
                        && prefa.put(sm[0], i + 1) != Integer.valueOf(-7) && prefb.put(sm[1], i + 1) != Integer.valueOf(-7) && prefab.put(sm[2], i + 1) != Integer.valueOf(-7))
                ? D.get(0).values().stream().mapToInt(v -> v).max().getAsInt() + "\n" : "");
    }
}
