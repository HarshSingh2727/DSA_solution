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
    public void reorderList(ListNode head) {

        if(head == null && head.next == null ){
            return  ;
        }
        Stack<ListNode> st = new Stack<>() ;
       
        ListNode temp = head ;

        ListNode slow = head ;
        ListNode fast = head ;
       

        while(fast.next != null  && fast.next.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
           

        }

       ListNode middle = slow ;
       slow = slow.next ;

       while(slow != null ){
            st.push(slow) ;
            slow = slow.next ;
       }

       ListNode second = head ;
       ListNode prev = null ;


    while(!st.isEmpty()  ){
         second =  temp.next ;

         
        temp.next = st.pop() ;
        temp = temp.next ;
        temp.next = second ;
        temp = second ;
         
        
    }
    temp.next = null ;

   
   

    
        
        
    }
}