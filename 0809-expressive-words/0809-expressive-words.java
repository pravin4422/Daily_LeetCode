
class Solution {
    public int expressiveWords(String s, String[] words) {
        int count = 0;

        for (String word : words) {
            if (isStretchy(s, word)) {
                count++;
            }
        }

        return count;
    }

    private boolean isStretchy(String s, String word) {
        int i = 0, j = 0;

        while (i < s.length() && j < word.length()) {
            if (s.charAt(i) != word.charAt(j)) {
                return false;
            }

            int count1 = 0, count2 = 0;
            char ch = s.charAt(i);

            while (i < s.length() && s.charAt(i) == ch) {
                count1++;
                i++;
            }

            while (j < word.length() && word.charAt(j) == ch) {
                count2++;
                j++;
            }

            if (count1 < count2 || (count1 != count2 && count1 < 3)) {
                return false;
            }
        }

        return i == s.length() && j == word.length();
    }
}
