//Search in a LinkedList.

public class Search_LL {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    //Iterative Approach
    public static boolean Search(Node head, int key) {

        while (head != null) {
            if (head.data == key) {
                return true;
            }
            head = head.next;
        }
        return false;
    }

    //Recursive Approach
    public static boolean Search2(Node head, int key) {


        if (head == null) {
            return false;
        }

        if (head.data == key) {
            return true;
        }

        return Search2(head.next, key);
    }

    public static void main(String[] args) {


        Node c1 = new Node(1);
        Node head = c1;

        Node c2 = new Node(2);
        Node c3 = new Node(3);
        Node c4 = new Node(4);

        c1.next = c2;
        c2.next = c3;
        c3.next = c4;
        int key = 3;

        boolean val = Search(head, key);
        System.out.println("Is the given key present in LL " + val);


    }
}
