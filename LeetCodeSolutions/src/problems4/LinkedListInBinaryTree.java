package problems4;

import java.util.*;

public class LinkedListInBinaryTree {

	// Definition for singly-linked list.
	public class ListNode {
		int val;
		ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}
	}

	// Definition for a binary tree node.
	public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}

	class Solution {
		public boolean isSubPath(ListNode head, TreeNode root) {
			ListNode curr = head;
			StringBuilder listSb = new StringBuilder();

			while (curr != null) {
				listSb.append(curr.val);
				curr = curr.next;
			}

			List<String> result = new ArrayList<>();
			dfs(root, new StringBuilder(), result);

			for (String path : result) {
				if (path.contains(listSb.toString())) {
					return true;
				}
			}
			return false;
		}

		private void dfs(TreeNode node, StringBuilder path, List<String> result) {
			if (node == null)
				return;

			int len = path.length(); // remember the length before this node
			path.append(node.val);

			if (node.left == null && node.right == null) {
				result.add(path.toString()); // leaf: save the path
			} else {

				dfs(node.left, path, result);
				dfs(node.right, path, result);
			}

			path.setLength(len); // backtrack
		}
	}
}
