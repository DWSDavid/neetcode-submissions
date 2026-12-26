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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int length = 0;
        ListNode cur1 = head;
        while (cur1 != null) {
            length++;
            cur1 = cur1.next;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy; // don't point to null
        ListNode cur = head;
        int i = 0; // remember the initialization of the index should not be starting by length
        while(cur != null){
            if(length - i == n){
                ListNode temp = cur.next;
                prev.next = temp;
                cur.next = null;
                }
            prev = cur;
            cur = cur.next;
            i++;
        }
        return dummy.next;
    }
}

