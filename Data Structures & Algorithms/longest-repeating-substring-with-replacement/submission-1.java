class Solution {
    public int characterReplacement(String s, int k) {

        int[] freq = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            // Add the current character
            char ch = s.charAt(right);
            freq[ch - 'A']++;

            // Update maximum frequency
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // Shrink window if replacements exceed k
            while ((right - left + 1) - maxFreq > k) {
                char leftChar = s.charAt(left);
                freq[leftChar - 'A']--;
                left++;
            }

            // Update the longest valid window
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
