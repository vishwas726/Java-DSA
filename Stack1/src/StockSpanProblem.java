import java.util.Arrays;
import java.util.Stack;

public class StockSpanProblem {

    public static void spanCal(int stock[], int span[]) {

        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        span[0] = 1;

        for (int i = 1; i < stock.length; i++) {
            int currPrice = stock[i];
            while (!stack.isEmpty() && currPrice >= stock[stack.peek()]) {
                stack.pop(); // Remove smaller or equal prices from the stack.
            }

            if (stack.isEmpty()) {
                span[i] = i + 1; // If the stack is empty, the span is the current day.
            } else {
                span[i] = i - stack.peek(); // Otherwise, it's the difference between the current day and the day at the top of the stack.
            }

            stack.push(i); // Push the current day onto the stack.
        }
    }

    public static void main(String[] args) {
        int stock[] = {100, 80, 60, 70, 60, 85, 100};
        int span[] = new int[stock.length];
        spanCal(stock, span);
        System.out.println(Arrays.toString(span));
    }
}
