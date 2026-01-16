public class ZigZagLinkList {


    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }


    }

    public static Node head;
    public static Node tail;

    public void addFirst(int data) {
        Node nNode = new Node(data);
        if (head == null) {
            head = tail = nNode;
            return;
        }
        nNode.next = head;
        head = nNode;
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;


        }

        return slow;

    }

    public static Node ZigZag() {


        Node mid = findMid(head);
        Node leftHead=head;
        Node rightHead = mid.next;
        mid.next = null;

        //reverse
        Node prev=null;
        Node curr=rightHead;
        Node Next;
while (curr!=null){

    Next=curr.next;
    curr.next=prev;

    prev=curr;
    curr=Next;
}

rightHead=prev;
        Node NextLeft;
        Node NextRight;
        while (leftHead != null && rightHead!=null){

          NextLeft=leftHead.next;


          leftHead.next=rightHead;

            NextRight=rightHead.next;


            rightHead.next=NextLeft;


        rightHead=NextRight;

           leftHead=leftHead.next;

        }

return head;

    }


    public static void main(String[] args) {
        ZigZagLinkList li = new ZigZagLinkList();
li.addFirst(6);
        li.addFirst(5);
        li.addFirst(4);
        li.addFirst(3);
        li.addFirst(2);
        li.addFirst(1);
        li.print();
        head= li.ZigZag();
        li.print();



    }
}
