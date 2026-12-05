/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode p1 = head;
        ListNode q = slow.next;
        slow.next = null;
        ListNode p2 = reverseList(q);
        int max = Integer.MIN_VALUE;
        while (p1 != null && p2 != null) {
            int maxSum = p1.val + p2.val;
            max = Math.max(max, maxSum);
            p1 = p1.next;
            p2 = p2.next;
        }
        return max;
    }

    private ListNode reverseList(ListNode head) {
        ListNode dummy = new ListNode();
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = dummy.next;
            dummy.next = curr;
            curr = next;
        }
        return dummy.next;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)