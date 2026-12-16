import java.util.HashMap;
import java.util.Map;

/**
 * Longest Substring Without Repeating Characters (LeetCode 3).
 *
 * Sliding window with a map of character -> last index seen.
 * When s[right] was seen inside the window, jump left to lastIndex + 1.
 * Use max(left, lastIndex + 1) so left never moves backwards
 * (e.g. "abba": at the final 'a', its old index 0 is already behind left = 2).
 *
 * Time:  O(n), one pass.
 * Space: O(k), k = alphabet size.
 */
public class LongestSubstringWithoutRepeating {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int left = 0, best = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastIndex.containsKey(ch)) {
                left = Math.max(left, lastIndex.get(ch) + 1);
            }
            lastIndex.put(ch, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(lengthOfLongestSubstring("abba"));     // 2
        System.out.println(lengthOfLongestSubstring(""));         // 0
    }
}
