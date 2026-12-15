
import java.util.*;

class Solution {
    public long kthLargestLevelSum(TreeNode root, int k) {

        if (root == null) return -1;

        Queue<TreeNode> q = new LinkedList<>();

        // Min Heap
        PriorityQueue<Long> pq = new PriorityQueue<>();

        q.add(root);

        while (!q.isEmpty()) {

            int size = q.size();
            long sum = 0;

            // Calculate current level sum
            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                sum += curr.val;

                if (curr.left != null)
                    q.add(curr.left);

                if (curr.right != null)
                    q.add(curr.right);
            }

            // Maintain only K largest sums
            pq.add(sum);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        // If total levels < K
        if (pq.size() < k) return -1;

        return pq.peek();
    }
}

