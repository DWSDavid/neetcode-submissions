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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // no leading 0
        ListNode res = new ListNode(0);
        ListNode cur = res;
        int carry = 0;

        while(l1 != null || l2 != null){
            int sum = 0;
            if(l1 != null){   
                sum += l1.val;
                l1 = l1.next;
            }
            if(l2 != null){
                sum += l2.val;
                l2 = l2.next;
            }
                sum += carry;
//            int sum = l1.val + l2.val + carry;
            int dig = sum%10;
            carry = sum/10; // the 10th value
            cur.next = new ListNode(dig);
            cur = cur.next;
        }

        if(carry != 0){
            cur.next = new ListNode(carry);
        }

        return res.next;
    }
}
