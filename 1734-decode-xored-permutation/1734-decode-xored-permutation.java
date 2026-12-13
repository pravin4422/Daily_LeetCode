
class Solution {
    public int[] decode(int[] encoded) {
        int n = encoded.length + 1;

        // XOR of all numbers from 1 to n
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total ^= i;
        }

        // XOR of perm[1], perm[2], ..., perm[n-1]
        int odd = 0;
        for (int i = 1; i < encoded.length; i += 2) {
            odd ^= encoded[i];
        }

        // Recover the first element
        int first = total ^ odd;

        int[] perm = new int[n];
        perm[0] = first;

        // Decode the remaining elements
        for (int i = 0; i < encoded.length; i++) {
            perm[i + 1] = perm[i] ^ encoded[i];
        }

        return perm;
    }
}
