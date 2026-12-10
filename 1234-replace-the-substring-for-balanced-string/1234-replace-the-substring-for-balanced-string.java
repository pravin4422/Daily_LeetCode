
class Solution {
    public int balancedString(String s) {

        int n = s.length();
        int target = n / 4;

        int[] freq = new int[128];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }

        // Already balanced
        if (freq['Q'] == target &&
            freq['W'] == target &&
            freq['E'] == target &&
            freq['R'] == target) {
            return 0;
        }

        int left = 0;
        int minLength = n;

        for (int right = 0; right < n; right++) {

            // Remove current character from outside window
            freq[s.charAt(right)]--;

            // Check whether remaining characters are balanced
            while (freq['Q'] <= target &&
                   freq['W'] <= target &&
                   freq['E'] <= target &&
                   freq['R'] <= target) {

                minLength = Math.min(minLength, right - left + 1);

                // Restore left character outside the window
                freq[s.charAt(left)]++;
                left++;
            }
        }

        return minLength;
    }
}
