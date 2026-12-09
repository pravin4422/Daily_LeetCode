class Solution {
    public int numFriendRequests(int[] ages) {
        int[] count = new int[121];

        for (int age : ages) {
            count[age]++;
        }

        int result = 0;

        for (int ageA = 1; ageA <= 120; ageA++) {
            for (int ageB = 1; ageB <= 120; ageB++) {
                if (ageB <= 0.5 * ageA + 7 ||
                    ageB > ageA ||
                    (ageB > 100 && ageA < 100)) {
                    continue;
                }

                result += count[ageA] * count[ageB];

                if (ageA == ageB) {
                    result -= count[ageA];
                }
            }
        }

        return result;
    }
}