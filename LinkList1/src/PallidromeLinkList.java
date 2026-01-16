import java.util.SortedMap;

public class PallidromeLinkList {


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

    void printl() {
        Node temp = head;
        while (temp != null) {

            System.out.print(temp.data + "->");
            temp = temp.next;
        }

        System.out.println("null");
    }

    Node findMid(Node head) {

        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

        }

        return slow;


    }

    boolean check() {

        if (head == null || head.next == null) {
            return true;
        }
        //find mid
        Node mid = findMid(head);
        Node prev = null;
        Node curr = mid;
        Node Next;


        while (curr != null) {

            Next = curr.next;

            curr.next = prev;

            prev = curr;
            curr = Next;
        }

         //Node Shead=prev;

        Node left = head;
        Node right = prev;

        while (right != null) {

            if (left.data != right.data) {

                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;


    }


    public static void main(String[] args) {
        PallidromeLinkList lii = new PallidromeLinkList();
        lii.addFirst(1);
        lii.addFirst(2);
        lii.addFirst(1);
        lii.printl();
        System.out.println("Check : " + lii.check());

    }
}
