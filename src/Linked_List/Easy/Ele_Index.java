// Get element in a Linked List by the index as an input.
public class Ele_Index {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static int Get_By_index(Node head, int key) {

        Node curr = head;

        for (int i = 1; i < key; i++) {
            curr = curr.next;
        }
        if (key > curr.data) {
            return -1;
        }
        return curr.data;
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        int key = 4;
        int res = Get_By_index(head, key);
        System.out.println(res);

    }
}
