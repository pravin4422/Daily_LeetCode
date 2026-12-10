
class Solution {
    public int equalSubstring(String s, String t, int maxCost) {

        int left = 0;
        int sum = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            int cost = Math.abs(s.charAt(right) - t.charAt(right));

            sum += cost;

            while (sum > maxCost) {

                sum -= Math.abs(s.charAt(left) - t.charAt(left));

                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
