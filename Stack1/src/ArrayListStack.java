import java.util.ArrayList;

public class ArrayListStack {

    static class stack {

        static ArrayList<Integer> li = new ArrayList<>();

        boolean isEmpty() {

            return li.size() == 0;
        }

        void push(int data) {

            li.add(data);

        }

        int pop() {
            if (isEmpty()) {

                return -1;
            }
            int top = li.size() - 1;
            li.remove(li.size() - 1);
            return top;

        }

        int peek() {
            if (isEmpty()) {

                return -1;
            }
            return li.get(li.size() - 1);


        }


    }


    public static void main(String[] args) {
        stack s = new stack();

        s.push(0);
        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {

            System.out.println(s.peek());

            s.pop();
        }

    }
}
