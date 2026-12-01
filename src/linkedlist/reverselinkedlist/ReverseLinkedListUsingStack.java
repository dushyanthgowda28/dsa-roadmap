package linkedlist.reverselinkedlist;

import java.util.Stack;

public class ReverseLinkedListUsingStack {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode reverseList(ListNode head) {

        if (head == null) {
            return null;
        }

        Stack<ListNode> stack = new Stack<>();

        // Step 1: Push all nodes into stack
        ListNode current = head;

        while (current != null) {
            stack.push(current);
            current = current.next;
        }

        // Step 2: Get new head
        head = stack.pop();
        current = head;

        // Step 3: Reverse the links
        while (!stack.isEmpty()) {
            current.next = stack.pop();
            current = current.next;
        }

        // Step 4: Last node points to null
        current.next = null;

        return head;
    }

    // Print linked list
    public static void printList(ListNode head) {
        ListNode current = head;

        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        // Create linked list
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        System.out.println("Original Linked List:");
        printList(head);

        // Reverse linked list
        head = reverseList(head);

        System.out.println("Reversed Linked List:");
        printList(head);
    }
}


//Time Complexity: O(n)
//Auxiliary Space Complexity: O(n) (Stack stores all nodes).