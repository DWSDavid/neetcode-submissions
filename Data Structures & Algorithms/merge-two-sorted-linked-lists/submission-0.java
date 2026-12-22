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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode m = new ListNode(0);// a new 0 node that list in front of the list 
        m.next = list1;
        ListNode  cur = m;
        while(cur.next != null && list2 != null){
            if(list2 != null){
                ListNode cur2 = list2;
                if(cur2.val < cur.next.val){
                    ListNode temp = cur.next;
                    cur.next = cur2;
                    list2 = list2.next; // be careful on the aliasing issue, cur2 and is pointing to the same place as list2 rn, so we need to move the list2
                    cur2.next = temp;
                }
                else{
                    cur = cur.next;
                }
            }
        }
        if(cur.next == null){
            cur.next = list2;
        }
        
        return m.next;
    }
}