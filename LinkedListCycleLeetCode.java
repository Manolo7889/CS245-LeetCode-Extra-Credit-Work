public class LinkedListCycleLeetCode {
    // https://leetcode.com/problems/linked-list-cycle/
    // Definition for singly-linked list.
    class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Solution: 
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next;

            if (slow.val == fast.val){
                return true;
            }
        }
        return false;
    }
}