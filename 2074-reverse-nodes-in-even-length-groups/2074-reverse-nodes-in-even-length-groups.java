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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode curr=head;
        int len=0;
        while(curr!=null){
            curr=curr.next;
            len++;
        }
        curr=head;
        int pSize=1;
        ListNode p=null;
        while(curr!=null){
            int aSize=Math.min(pSize,len);
            if(aSize%2==0){
                //reverse
                ListNode prev=null,pp=p.next;
                int counter=0;
                while(counter<aSize){
                    counter++;
                    ListNode next=curr.next;
                    curr.next=prev;
                    prev=curr;
                    curr=next;
                }
                p.next=prev;
                pp.next=curr;
                p=pp;

            }
            else{
                int counter=0;
                while(counter<aSize){
                    p=curr;
                    curr=curr.next;
                    counter++;
                
                }
            }
            pSize++;
            len-=aSize;
        }
        return head;
    }
}