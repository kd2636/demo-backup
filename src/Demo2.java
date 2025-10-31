import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo2 {

  public static void main(String[] args) {
    String x = "hello worldd";


    Map<Character, Integer> map =  x.chars()
        .mapToObj(i -> (char)i)
        .collect(Collectors.toMap(
            c -> c,
            c -> 1,
            (existing, replacement) -> existing + replacement,
            () -> new LinkedHashMap<>()
        ));

    //System.out.println(map);

    Character ans = map.entrySet().stream()
        .filter(entry -> entry.getValue() >= 2)
        .collect(Collectors.toUnmodifiableList()).get(1).getKey();

    System.out.println(ans);


  }
}
