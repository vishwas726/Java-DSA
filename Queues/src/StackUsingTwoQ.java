import java.util.LinkedList;
import java.util.Queue;
//creating stack using two queue


public class StackUsingTwoQ {

    static class Stack {

        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        void push(int data) {

            if (!q1.isEmpty()) {
                q1.add(data);

            } else {
                q2.add(data);

            }


        }

        int pop() {
            if (q1.isEmpty() && q2.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            if (!q1.isEmpty()) {

                while (!q1.isEmpty()) {
                    int i = q1.remove();

                    if (q1.isEmpty()) {
                        return i;
                    }

                    q2.add(i);

                }
            } else {


                while (!q2.isEmpty()) {


                    int i = q2.remove();

                    if (q2.isEmpty()) {
                        return i;
                    }

                    q1.add(i);
                }
            }

            return -1;

        }

        int peek() {
            if (q1.isEmpty() && q2.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            int i = -1;
            if (!q1.isEmpty()) {

                while (!q1.isEmpty()) {

                    i = q1.remove();
                    q2.add(i);


                }

            } else {

                while (!q2.isEmpty()) {

                    i = q2.remove();
                    q1.add(i);


                }
            }
            return i;
        }

    }

    public static void main(String[] args) {
        Stack s=new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while (!s.isEmpty()){

            System.out.println(s.peek());
            s.pop();

        }

    }
}
