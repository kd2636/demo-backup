import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo {

  public static void main(String[] args) throws IOException {
    String s = "eat,tea,ten,ate,net,bat";
    // output the 3 groups

    //eat,tea

    List<String> words = List.of("eat", "tea", "ten", "ate", "net", "bat");

    List<String> sortedWords = words.stream().map(word -> {
      char[] charArr = word.toCharArray();
      Arrays.sort(charArr);
      return new String(charArr);
    }).toList();

    List<String> ans =  sortedWords.stream().distinct().collect(Collectors.toList());
    System.out.println(ans);


    Map<String, List<String>> map = new HashMap<>();

    for (String word : words) {
      char[] charArr = word.toCharArray();
      Arrays.sort(charArr);
      String sortedWord = new String(charArr);

      List<String> value = map.getOrDefault(sortedWord, new ArrayList<>());
      value.add(word);

      map.put(sortedWord, value);
    }

    System.out.println(map);


//    Map<String, List<String>> map2 = words.stream().collect(Collectors.toMap(
//        word -> sort(word),
//        word -> Arrays.asList(word),
//        (exisiting, replacement) -> {
//          exisiting.addAll(replacement);
//          return exisiting;
//        })
//    );

    Map<String, List<String>> map2 = words.stream().collect(Collectors.groupingBy(word -> sort(word)));
    System.out.println(map2);

  }

  private static String sort(String word) {
    char[] w = word.toCharArray();
    Arrays.sort(w);
    return new String(w);
  }
}



