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
        int car = 0;
        ListNode temp1 = new ListNode(0);
        ListNode k = temp1;
        while(l1!=null || l2!=null){
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            int p = val1 + val2 +car;            
            car = p/10;
            p = p%10;
            k.next = new ListNode(p);
            k= k.next;
            
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
              
        }
            
        if(car > 0) k.next = new ListNode(1); 
        return temp1.next; 
    }
}