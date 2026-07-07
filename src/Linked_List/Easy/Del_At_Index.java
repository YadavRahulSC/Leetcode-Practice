//Delete an element in a Linked List at a given index.
public class Del_At_Index {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node DelAtIndex(Node head, int key) {

        if (head == null) {
            return null;
        }

        Node first = head;
        Node second = null;

        for (int i = 1; i <= key - 1; i++) {
            second = first;
            first = first.next;
        }
        second.next = first.next;
        return head;

    }

    public static void print(Node head) {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + "->");
            curr = curr.next;
        }
        System.out.print("null");
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        int key = 3;

        head = DelAtIndex(head, key);

        print(head);


    }
}
