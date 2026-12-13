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
    public ListNode mergeKLists(ListNode[] lists) {
         PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );
        for(int i=0;i<lists.length ;i++){
            if (lists[i] != null){
                minHeap.add(lists[i]);
            }

        }
        ListNode dummy= new ListNode(-1);
        ListNode temp = dummy;
        while(!minHeap.isEmpty()){
            ListNode it = minHeap.poll();
            if(it.next != null){
                minHeap.add(it.next);
            }
            temp.next = it;
            temp = temp.next;

        }
        return dummy.next;
    }
}
