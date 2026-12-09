class Solution {
    public int[] numMovesStonesII(int[] stones) {
        Arrays.sort(stones);

        int n = stones.length;
        int maxMoves = Math.max(
            stones[n - 1] - stones[1] - n + 2,
            stones[n - 2] - stones[0] - n + 2
        );

        int minMoves = n;

        for (int i = 0, j = 0; i < n; i++) {
            while (j + 1 < n && stones[j + 1] - stones[i] + 1 <= n) {
                j++;
            }

            int count = j - i + 1;

            if (count == n - 1 && stones[j] - stones[i] == n - 2) {
                minMoves = Math.min(minMoves, 2);
            } else {
                minMoves = Math.min(minMoves, n - count);
            }
        }

        return new int[]{minMoves, maxMoves};
    }
}