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
    public ListNode swapNodes(ListNode head, int k) {
        int n = 1;
        ListNode temp = head;
        while(temp.next!=null){
            temp = temp.next;
            n = n+1;
        }

        ListNode firstNode = head;
        for(int i = 1;i<k;i++){
            firstNode= firstNode.next;
        }

        ListNode secondNode = head;
        for(int i=1;i<n-k+1;i++){
            secondNode = secondNode.next;
        }

        int tempData = secondNode.val;
        secondNode.val = firstNode.val;
        firstNode.val = tempData;
        return head;
    }
}