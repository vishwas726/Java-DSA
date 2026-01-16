public class LinkListStack {


    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;


        }


    }

    static class stack {
        static Node head = null;


        public void push(int data) {

            Node nNode = new Node(data);

            if (head == null) {

                head = nNode;
                return;
            }
            nNode.next = head;
            head = nNode;

        }

        public static int pop() {

            if (head == null) {

                return -1;
            }

            int data = head.data;

            head = head.next;
            return data;

        }

        public static int peek() {

            if (head == null) {


                return -1;
            }
            return head.data;

        }
        public  boolean isEmpty(){


            return head==null;
        }

    }

    public static void main(String[] args) {


stack s =new stack();
s.push(1);
s.push(2);
s.push(3);


while (!s.isEmpty()){
    System.out.println(s.peek());
    s.pop();


}


    }


}
