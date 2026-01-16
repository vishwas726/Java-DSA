public class searchLinklist {

    public static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;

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

    void addLast(int data) {

        Node nNode = new Node(data);

        if (head == null) {

            head = tail = nNode;
            return;
        }

        tail.next = nNode;
        tail = nNode;


    }

    void print() {
        Node temp = head;

        while (temp != null) {

            System.out.print(temp.data + "->");
            temp = temp.next;

        }

        System.out.print("null");

    }

    int iterativeSearch(int key) {

        int i = 0;
        Node temp = head;
        while (temp != null) {


            if (temp.data == key) {
                return i;

            }
            i++;
            temp = temp.next;


        }
        return -1;
    }

    int recursion(int key, Node head) {

        if (head == null) {

            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = recursion(key, head.next);

        if (idx == -1) {
            return -1;
        }
        return idx + 1;

    }

    int recursionSearch(int key) {

        return recursion(key, head);

    }

    public static void main(String[] args) {
        searchLinklist li = new searchLinklist();

        li.addFirst(1);
        li.addFirst(0);
        li.addLast(2);
        li.addLast(3);


        li.print();
        System.out.println();
        System.out.println("index : " + li.iterativeSearch(2));
        System.out.println("index : " + li.recursionSearch(3));

    }
}
