public class MergeSort {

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

    public static Node MergeSort(Node head) {

        //base case (when every node is alone)
        if (head == null || head.next == null) {

            return head;

        }


        //find mid

        Node mid = findMid(head); //previous of mid

        Node rightHead = mid.next;
        mid.next = null;

        Node left=MergeSort(head);
        Node right=  MergeSort(rightHead);


        return Merge(left, right);

    }

    public static Node Merge(Node head1, Node head2) {

        Node mergeList = new Node(-1);

        Node temp = mergeList;
        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {


                temp.next = head1;
                head1 = head1.next;


            } else {

                temp.next = head2;
                head2 = head2.next;

            }
            temp = temp.next;


        }
        while (head1 != null) {

            temp.next = head1;
            temp = temp.next;
            head1 = head1.next;
        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergeList.next;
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


//    public static Node MergeSort(Node head) {
//        if (head == null || head.next == null) {
//            return head;
//        }
//
//        Node mid = findMid(head);
//        Node rightHead = mid.next;
//        mid.next = null;
//        Node newLeft = MergeSort(head);
//        Node newRight = MergeSort(rightHead);
//
//        return merge(newLeft, newRight);
//    }
//
//    static Node merge(Node head1, Node head2) {
//        Node mergeLL = new Node(-1);
//        Node temp = mergeLL;
//
//        while (head1 != null && head2 != null) {
//            if (head1.data <= head2.data) {
//                temp.next = head1;
//                head1 = head1.next;
//            } else {
//                temp.next = head2;
//                head2 = head2.next;
//            }
//            temp = temp.next;
//        }
//
//        while (head1 != null) {
//            temp.next = head1;
//            head1 = head1.next;
//            temp = temp.next;
//        }
//
//        while (head2 != null) {
//            temp.next = head2;
//            head2 = head2.next;
//            temp = temp.next;
//        }
//
//        return mergeLL.next;
//    }
//
//    public static Node findMid(Node head) {
//        Node slow = head;
//        Node fast = head.next;
//
//        while (fast != null && fast.next != null) {
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//
//        return slow;
//    }

    public static void main(String[] args) {
        MergeSort li = new MergeSort();

        li.addFirst(5);
        li.addFirst(1);
        li.addFirst(3);
        li.addFirst(2);
        li.addFirst(4);

        System.out.println("Original List:");
        li.print();

        head = MergeSort(head);

        System.out.println("Sorted List:");
        li.print();
    }
}
