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
    public ListNode mergeTwoLists(ListNode t1, ListNode t2) {
        ListNode d=new ListNode(-1);
        ListNode curr=d;

        while(t1!=null && t2!=null)
        {
            if(t1.val<=t2.val)
            {
                curr.next=t1;
                t1=t1.next;
            }
            else
            {
                curr.next=t2;
                t2=t2.next;
            }
            curr=curr.next;
        }

        if(t1!=null)
        {
            curr.next=t1;
        }
        else
        {
            curr.next=t2;
        }

       return d.next;

        
    }
}