class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int[] result = new int[num_people];

        int give = 1;
        int index = 0;

        while (candies > 0) {
            int amount = Math.min(candies, give);

            result[index] += amount;
            candies -= amount;

            give++;
            index = (index + 1) % num_people;
        }

        return result;
    }
}