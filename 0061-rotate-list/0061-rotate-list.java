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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null || k == 0){
            return head;
        }
        ListNode temp = head;
        int size = 0;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        k = k % size;
        if(k==0){
            return head;
        }
        ListNode ntail = head;
        for(int i = 1 ; i<size - k ; i++){
            ntail= ntail.next;
        }
        ListNode newhead = ntail.next;
        temp = head;

        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = head;
        ntail.next = null;
        return newhead;
    }
}