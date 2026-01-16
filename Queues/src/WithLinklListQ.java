public class WithLinklListQ {


    static class Node {
        int data;
        Node next;

        Node(int data) {

            this.data = data;
            this.next = null;

        }
    }

    static class Queue {

        static Node head = null;
        static Node tail = null;

        boolean isEmpty() {


            return head == null;
        }

        void add(int data) {
            Node nNode = new Node(data);
            if (head == null) {

                head = tail = nNode;
                return;
            }
            tail.next = nNode;
            tail = nNode;


        }

        int remove() {
            if (isEmpty()) {

                System.out.println("Queue is empty");
                return -1;
            }
            int data = head.data;
            head = head.next;
            return data;

        }
        int peek(){

            return head.data;

        }


    }


    public static void main(String[] args) {
        Queue q =new Queue();
        q.add(1);
        q.add(2);
        q.add(3);


        while (!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }


    }


}
