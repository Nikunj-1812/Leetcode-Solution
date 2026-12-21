
class Solution {
    public int longestSubstring(String s, int k) {

        if (s == null || s.length() == 0) return 0;

        int[] chars = new int[26];

        // Calculate frequency
        for (int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a']++;
        }

        // Check whether entire string is valid
        boolean flag = true;

        for (int i = 0; i < 26; i++) {
            if (chars[i] > 0 && chars[i] < k) {
                flag = false;
                break;
            }
        }

        if (flag) return s.length();

        int result = 0;
        int st = 0, curr = 0;

        while (curr < s.length()) {

            if (chars[s.charAt(curr) - 'a'] < k) {

                result = Math.max(
                    result,
                    longestSubstring(s.substring(st, curr), k)
                );

                st = curr + 1;
            }

            curr++;
        }

        result = Math.max(
            result,
            longestSubstring(s.substring(st), k)
        );

        return result;
    }
}
