public class RemoveCycle {


    class Node {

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

    void cycle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;

            fast = fast.next.next;

            if (slow == fast) {

                System.out.println("Cycle is detected");
                return;
            }


        }
        System.out.println("There is No Cycle is Detected");

    }

    void removeCycle() {

        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {

                cycle = true;
                break;

            }

        }
        slow = head;
        if (!cycle) {
            return;

        }
        Node prev = null;
        while (slow != fast) {


            slow = slow.next;
            prev = fast;

            fast = fast.next;

        }
        prev.next = null;


    }


    public static void main(String[] args) {
        RemoveCycle li = new RemoveCycle();

        li.addFirst(5);
        li.addFirst(4);
        li.addFirst(3);
        li.addFirst(2);
        li.addFirst(1);

        li.cycle();

        tail.next = head.next.next;  //cycle

        li.cycle();
        li.removeCycle();
        li.cycle();

    }
}
