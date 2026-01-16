public class ReverseDoublyLinkList {


    class Node{
int data;
Node next;
Node prev;
        Node (int data){
            this.next=null;
            this.prev=null;

            this.data=data;
        }
    }
public static Node head;
 public static Node tail;



 void addFirst(int data){

     Node nNode =new Node(data);

     if (head==null){

         tail=head=nNode;
         return;
     }
     nNode.next=head;
     head.prev=nNode;
    head= nNode;

 }
void reverse(){

     if (head==null){
         return;
     }

     Node Prev=null;
     Node curr=head;
     Node Next;

     while (curr!=null){

         Next=curr.next;
         curr.next=Prev;

         curr.prev=Next; //for previous


         Prev=curr;
         curr=Next;


     }
     head=Prev;

}
 void print(){

     Node temp=head;
     while (temp!=null){


         System.out.print(temp.data+"<->");
         temp=temp.next;

     }
     System.out.print("null");
     System.out.println();

 }
    public static void main(String[] args) {


    ReverseDoublyLinkList li=new ReverseDoublyLinkList();
        li.addFirst(3);
        li.addFirst(2);
        li.addFirst(1);


        li.reverse();

li.print();

    }
}
