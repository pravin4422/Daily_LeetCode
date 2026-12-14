
class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] freq = new int[26];

        // Count characters in chars
        for (char ch : chars.toCharArray()) {
            freq[ch - 'a']++;
        }

        int result = 0;

        // Check each word
        for (String word : words) {
            int[] count = new int[26];
            boolean valid = true;

            for (char ch : word.toCharArray()) {
                count[ch - 'a']++;

                if (count[ch - 'a'] > freq[ch - 'a']) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                result += word.length();
            }
        }

        return result;
    }
}
