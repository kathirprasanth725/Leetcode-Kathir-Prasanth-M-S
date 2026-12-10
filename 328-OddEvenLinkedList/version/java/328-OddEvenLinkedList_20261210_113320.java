// Last updated: 12/10/2026, 11:33:20 AM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode oddEvenList(ListNode head) {
13 if(head == null || head.next == null) return head;
14        ListNode dummy=head;
15        ListNode even =head.next;
16        ListNode evenhead = even;
17
18    
19
20        while(even != null && even.next != null){
21
22            dummy.next=even.next;
23            dummy=dummy.next;
24
25            even.next=dummy.next;
26            even=even.next;
27        }
28           
29           dummy.next=evenhead;
30           return head;
31    }
32}