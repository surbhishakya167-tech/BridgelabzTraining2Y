import java.util.Stack;

public class SortStack {
    static void sort(Stack<Integer> stack) {
        if (stack.isEmpty()) return;
        int value = stack.pop();
        sort(stack);
        insert(stack, value);
    }

    static void insert(Stack<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() >= value) {
            stack.push(value);
            return;
        }
        int top = stack.pop();
        insert(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);
        sort(stack);
        System.out.println(stack);
        System.out.println("Smallest element is at the top.");
    }
}
