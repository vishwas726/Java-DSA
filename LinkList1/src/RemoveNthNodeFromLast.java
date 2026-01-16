public class RemoveNthNodeFromLast {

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
void removeLastNth(int n){

     Node temp=head;
     int size=0;
     while (temp!=null){

         size++;
         temp=temp.next;


     }

     if(n==size){

         head=head.next;
         return;
     }
     Node prev=head;
     int i=1;
     while (i<size-n){

         prev=prev.next;
         i++;

     }
//now pre is the our nths previous
     prev.next=prev.next.next;







}
    public static void main(String[] args) {
        RemoveNthNodeFromLast lii = new RemoveNthNodeFromLast();
        lii.addFirst(5);
        lii.addFirst(4);
        lii.addFirst(3);
        lii.addFirst(2);
        lii.addFirst(1);
        lii.printl();

lii.removeLastNth(3);

       lii.printl();

    }


}
