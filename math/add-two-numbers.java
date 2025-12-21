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
        ListNode start = null;
        ListNode temp = start;
        while(l1 != null && l2 != null){
            int inf = l1.val + l2.val;
            temp = new ListNode(inf, temp);
            temp = temp.next;
        }
        return start;
        
    }
}