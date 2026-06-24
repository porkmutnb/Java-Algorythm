import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FindFirstNonRepeatChar {
    public static void main(String[] args) {
        String str = "happy";
        System.out.println("First non-repeating character in '" + str + "' is (using Map): " + findFirstNonRepeatChar(str));
        System.out.println("First non-repeating character in '" + str + "' is (using Stream): " + findFirstNonRepeatCharUsingStream(str));
    }

    private static char findFirstNonRepeatChar(String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();
        for (char c : str.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }
        for (char c : str.toCharArray()) {
            if (charCountMap.get(c) == 1) {
                return c;
            }
        }
        return '\0'; // Return null character if no non-repeating character is found
    }

    private static char findFirstNonRepeatCharUsingStream(String str) {
        Map<Character, Long> charCountMap = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        return str.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> charCountMap.get(c) == 1)
                .findFirst()
                .orElse('\0'); // Return null character if no non-repeating character is found
    }

}
