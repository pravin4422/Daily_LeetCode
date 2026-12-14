/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

import java.util.*;

class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    int maxFreq = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        if (root == null) {
            return new int[0];
        }

        calculateSum(root);

        List<Integer> result = new ArrayList<>();

        for (int sum : map.keySet()) {
            if (map.get(sum) == maxFreq) {
                result.add(sum);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private int calculateSum(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int left = calculateSum(node.left);
        int right = calculateSum(node.right);

        int sum = node.val + left + right;

        int frequency = map.getOrDefault(sum, 0) + 1;
        map.put(sum, frequency);

        maxFreq = Math.max(maxFreq, frequency);

        return sum;
    }
}
