# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution(object):
    def findSecondMinimumValue(self, root):
        """
        :type root: Optional[TreeNode]
        :rtype: int
        """
        if not root.left:
            return -1

        nodes_queue = deque([root])
        second_min = float('inf')
        min_val = root.val

        while nodes_queue:
            current_node = nodes_queue.popleft()

            if current_node.left:
                nodes_queue.append(current_node.left)
                nodes_queue.append(current_node.right)

                if current_node.left.val > min_val:
                    second_min = min(second_min, current_node.left.val)

                if current_node.right.val > min_val:
                    second_min = min(second_min, current_node.right.val)

        return -1 if second_min == float('inf') else second_min
        