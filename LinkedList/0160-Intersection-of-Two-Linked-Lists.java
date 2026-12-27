public class Solution {
public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
ListNode pA = headA;
ListNode pB = headB;

while (pA != pB) {  
        if (pA == null) {  
            pA = headB;  
        } else {  
            pA = pA.next;  
        }  

        if (pB == null) {  
            pB = headA;  
        } else {  
            pB = pB.next;  
        }  
    }  

    return pA;  
}

}
