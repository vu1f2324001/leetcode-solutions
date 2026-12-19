class Solution {
public ListNode sortList(ListNode head) {
if (head == null || head.next == null) {
return head;
}

int n = 0;  
    ListNode node = head;  

    while (node != null) {  
        n++;  
        node = node.next;  
    }  

    ListNode dummy = new ListNode(0);  
    dummy.next = head;  

    for (int size = 1; size < n; size *= 2) {  
        ListNode prev = dummy;  
        ListNode curr = dummy.next;  

        while (curr != null) {  
            ListNode left = curr;  
            ListNode right = split(left, size);  
            curr = split(right, size);  

            prev = merge(prev, left, right);  
        }  
    }  

    return dummy.next;  
}  

private ListNode split(ListNode head, int size) {  
    if (head == null) {  
        return null;  
    }  

    for (int i = 1; i < size && head.next != null; i++) {  
        head = head.next;  
    }  

    ListNode next = head.next;  
    head.next = null;  

    return next;  
}  

private ListNode merge(ListNode prev, ListNode left, ListNode right) {  
    ListNode tail = prev;  

    while (left != null && right != null) {  
        if (left.val <= right.val) {  
            tail.next = left;  
            left = left.next;  
        } else {  
            tail.next = right;  
            right = right.next;  
        }  

        tail = tail.next;  
    }  

    tail.next = (left != null) ? left : right;  

    while (tail.next != null) {  
        tail = tail.next;  
    }  

    return tail;  
}

}
