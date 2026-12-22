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

class Solution {

    private class Pair {
        TreeNode node;
        long idx;

        Pair(TreeNode node, long idx) {
            this.node = node;
            this.idx = idx;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) return 0;

        long ans = 0;

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        while (!q.isEmpty()) {

            int size = q.size();

            // Minimum index of current level
            long min = q.peek().idx;

            long first = 0;
            long last = 0;

            for (int i = 0; i < size; i++) {

                Pair currPair = q.poll();

                TreeNode curr = currPair.node;

                // Normalize index to avoid overflow
                long curr_idx = currPair.idx - min;

                if (i == 0) {
                    first = curr_idx;
                }

                if (i == size - 1) {
                    last = curr_idx;
                }

                if (curr.left != null) {
                    q.offer(new Pair(curr.left, curr_idx * 2 + 1));
                }

                if (curr.right != null) {
                    q.offer(new Pair(curr.right, curr_idx * 2 + 2));
                }
            }

            ans = Math.max(ans, last - first + 1);
        }

        return (int) ans;
    }
}