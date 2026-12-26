
class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        int[] need = new int[128];

        // Store the required frequency of each character.
        for (char ch : t.toCharArray()) {
            need[ch]++;
        }

        int missing = t.length();

        int left = 0;
        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            // Include the current character in the window.
            if (need[current] > 0) {
                missing--;
            }
            need[current]--;

            // Window is valid: try to shrink it.
            while (missing == 0) {
                int windowLength = right - left + 1;

                if (windowLength < minLength) {
                    minLength = windowLength;
                    start = left;
                }

                char removed = s.charAt(left);
                need[removed]++;

                // Removing this character makes the window invalid.
                if (need[removed] > 0) {
                    missing++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }
}
