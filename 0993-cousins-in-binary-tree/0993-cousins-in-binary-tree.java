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
    public boolean isCousins(TreeNode root, int x, int y) {
        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();

            boolean foundX = false;
            boolean foundY = false;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                if (node.left != null && node.right != null) {
                    if ((node.left.val == x && node.right.val == y) ||
                        (node.left.val == y && node.right.val == x)) {
                        return false;
                    }
                }

                if (node.left != null) {
                    if (node.left.val == x) foundX = true;
                    if (node.left.val == y) foundY = true;

                    queue.offer(node.left);
                }

                if (node.right != null) {
                    if (node.right.val == x) foundX = true;
                    if (node.right.val == y) foundY = true;

                    queue.offer(node.right);
                }
            }

            // Both nodes must be at the same level
            if (foundX && foundY) {
                return true;
            }

            // Only one node found at this level
            if (foundX || foundY) {
                return false;
            }
        }

        return false;
    }
}
