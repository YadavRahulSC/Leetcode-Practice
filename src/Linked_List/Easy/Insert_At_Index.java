//Insert an element in a Linked List at a given index.
public class Insert_At_Index {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }


    public static Node Ins_Be(Node head, int key) {
        if (head == null) {
            return null;
        }

        Node newNode = new Node(17);

        Node curr = head;
        Node prev = null;

        for (int i = 1; i <= key - 1; i++) {
            prev = curr;
            curr = curr.next;
        }
        newNode.next = curr;
        prev.next = newNode;
        return head;
    }

    public static void print(Node head) {
        Node poi = head;

        while (poi != null) {
            System.out.print(poi.data + "->");
            poi = poi.next;
        }
        System.out.print("null");
    }


    public static void main(String[] args) {

        int key = 3;
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head = Ins_Be(head, key);

        print(head);

    }
}
