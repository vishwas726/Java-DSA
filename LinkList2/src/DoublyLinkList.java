public class DoublyLinkList {

    class Node {


        int data;
        Node next;
        Node prev;

        Node(int data) {

            this.data = data;
            this.next = null;
            this.prev = null;

        }


    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {


        Node nNode = new Node(data);
        if (head == null) {
            head = tail = nNode;
            size++;
            return;
        }

        nNode.next = head;

        head.prev = nNode;

        head = nNode;
        size++;

    }


    public void removeFirst() {
        if (head.next == null) {

            head = tail = null;
            size--;
        }
        if (head== null) {
            System.out.println("empty");

return;
        }
        head = head.next;
        head.prev = null;
        size--;

    }


    void print() {

        Node temp = head;

        while (temp != null) {

            System.out.print(temp.data + "->");
            temp = temp.next;


        }
        System.out.print("null");

    }

    void printPrev() {

        Node temp = tail;

        while (temp != null) {

            System.out.print(temp.data + "->");
            temp = temp.prev;


        }
        System.out.print("null");

    }

    void removeLast(){

        if(head.next==null){


           tail= head=null;
        }

        tail=tail.prev;
        tail.next=null;


    }

    void addLast(int data){
        Node nNode =new Node(data);
       if(head==null){

           head=tail=nNode;
           return;
       }
       tail.next=nNode;
       nNode.prev=tail;
       tail=nNode;



    }
    public static void main(String[] args) {
        DoublyLinkList li = new DoublyLinkList();
        li.addFirst(3);
        li.addFirst(2);
        li.addFirst(1);

        li.print();
        System.out.println();
        li.printPrev();

        li.removeFirst();
        System.out.println();
        li.print();
        System.out.println();
        li.removeLast();
        li.print();

        System.out.println();
        li.addLast(100);
        li.print();
    }

}
