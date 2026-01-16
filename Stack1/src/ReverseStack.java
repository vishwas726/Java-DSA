import java.util.Stack;

public class ReverseStack {

    static void reverseStack(Stack<Integer> s) {
        if (s.isEmpty()) {
            return;
        }
        int val = s.pop();
        reverseStack(s);

        pushBottom(s, val);


    }

    static void pushBottom(Stack<Integer> s, int data) {


        if (s.isEmpty()) {

            s.push(data);
            return;
        }
        int val = s.pop();
        pushBottom(s, data);
        s.push(val);


    }


    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        System.out.println(s);

        reverseStack(s);

        System.out.println(s);

    }
}
