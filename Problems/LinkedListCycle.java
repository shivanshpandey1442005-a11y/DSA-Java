public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        // Move slow by 1 step and fast by 2 steps
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            // If both pointers meet, a cycle exists
            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}