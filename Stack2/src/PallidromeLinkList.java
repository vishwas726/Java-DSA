import java.util.Stack;

public class PallidromeLinkList {

    class Node{

        char data;
        Node next;
        Node(char data){
            this.data=data;
            this.next=null;

        }

    }

    public static Node head;

    void add(char data){
        Node nNode =new Node(data);

        if(head==null){

           head= nNode;
            return;
        }

        nNode.next=head;
        head=nNode;

    }


public static void check(PallidromeLinkList list){

    Stack<Character>stack=new Stack<>();

    Node temp=head;
    while (temp!=null){

        stack.push(temp.data);
        temp=temp.next;
    }
    temp=head;
    while (!stack.isEmpty()){

        if(stack.pop() != temp.data){
            System.out.println("The Linklist Is not Pallidrome ");
            return;
        }
        temp=temp.next;

    }


    System.out.println("LinkList IS Pallidrome");

}
    public static void main(String[] args) {
       PallidromeLinkList List=new PallidromeLinkList();

        List.add('A');
        List.add('B');
        List.add('C');
        List.add('B');
        List.add('A');
     //   List.add('Z');
        check(List);



    }
}
