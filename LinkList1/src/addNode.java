public class addNode {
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
    public static int size;

    void addFirst(int data) { //O(1) time
        //create new node
        Node nNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = nNode;
            return;
        }
        //new node next=new head
        nNode.next = head;

        //head = nnode
        head = nNode;

    }

    void addLast(int data) {

        Node Nnode = new Node(data); //create node

        size++;
        if (head == null) {

            head = tail = Nnode;
            return;
        }

        tail.next = Nnode;

        tail = Nnode;


    }

    void print() { //O(n)

        Node temp = head;
        while (temp != null) {

            System.out.print(temp.data + " ->");
            temp = temp.next;

        }
        System.out.println("null");

    }

    void add(int idx, int data) {  //add in the middle
        if (idx == 0) {
            addFirst(data);
            return;
        }

        Node nNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while (i < idx - 1) { //to find previous index

            temp = temp.next;
            i++;
        }


        nNode.next = temp.next;
        temp.next = nNode;

    }


    int removeFirst() { //remove from first
        if (size == 0) {

            System.out.println(" Linklist is empty");
            return -1;

        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }


        int val = head.data;
        head = head.next;
        size++;
        return val;

    }

    int removeLast() { // remove tail

        if (size == 0) {
            System.out.println("LinkList is empty");
            return -1;
        } else if (size == 1) {
            int val = tail.data;
            head = tail = null;
            size = 0;
            return val;

        }

        Node prev = head;


//        i=0;
//        while (i < size - 2) {
//
//            prev = prev.next;
//            i++;
//
//        }

        while (prev.next.next != null) {

            prev = prev.next;


        }
        int val = tail.data;//prev.next.data
        prev.next = null;
        tail = prev;
        size--;
        return val;

    }

    public static void main(String[] args) {

        addNode li = new addNode();
        li.print();

        li.addFirst(1);
        li.print();

        li.addFirst(0);
        li.print();

        li.addLast(2);
        li.print();

        li.addLast(3);
        li.print();



        li.removeFirst();
        li.print();

        System.out.println("size : " + li.size);

        System.out.println(li.removeLast());
        li.print();
    }
}
