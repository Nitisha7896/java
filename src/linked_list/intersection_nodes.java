package linked_list;

public class intersection_nodes {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode insertAtBeginning(ListNode head, int value) {

        ListNode newNode = new ListNode(value);

        newNode.next = head;
        head = newNode;

        return head;
    }

    public static void main(String[] args) {

        ListNode head = null;

        head = insertAtBeginning(head, 30);
        head = insertAtBeginning(head, 20);
        head = insertAtBeginning(head, 10);

        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}