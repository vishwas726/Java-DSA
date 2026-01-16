import java.util.SortedMap;

public class ReverseLinklist {

    public static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;

    void addFirst(int data) {

        Node nNode = new Node(data);
        if (head == null) {
            head = tail = nNode;
            return;
        }
        nNode.next = head;
        head = nNode;

    }

    public void reverse() {

        Node prev = null;
        Node curr = tail = head;
        Node Next;

        while (curr != null) {
            Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;


        }

        head = prev; //last wale ko head banane ke liye

    }

    void printl() {
        Node temp = head;
        while (temp != null) {

            System.out.print(temp.data + "->");
            temp = temp.next;
        }

        System.out.println("null");
    }

    void reverse1() { //for practice

        Node Curr = head;
        Node Prev = null;
        Node Next;
        tail = head;
        while (Curr != null) {
            Next = Curr.next;

            Curr.next = Prev;


            Prev = Curr;
            Curr = Next;
//            Next = Curr.next;

        }
        head = Prev;

    }

    public static void main(String[] args) {

        ReverseLinklist lii = new ReverseLinklist();

        lii.addFirst(5);
        lii.addFirst(4);
        lii.addFirst(3);
        lii.addFirst(2);
        lii.addFirst(100);
        lii.printl();
        lii.reverse1();
        lii.printl();


    }


}
