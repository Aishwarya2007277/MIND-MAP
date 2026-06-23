import java.util.*;
public class groupAnagrams {
    public static void main(String[] args) {
        String[] words = {
            "CAT", "RATS", "ATE", "STAR",
            "TEA", "ARTS", "EAT", "BOOK", "ACT"
        };

        // Key -> sorted word, Value -> list of anagrams
        Map<String, List<String>> map = new LinkedHashMap<>();
        for (String word : words) {
            char[] ch = word.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(word);
        }

        // Printing output in required format
        for (List<String> group : map.values()) {
            System.out.print(group.get(0) + " : ");
            for (String word : group) {
                System.out.print(word + " ");
            }
            System.out.println();
        }
    }
}
