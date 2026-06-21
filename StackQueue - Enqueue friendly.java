import java.util.Stack;

public class StackQueueEnqueueFriendly {
    Stack<Integer> mainStack = new Stack<>();
    Stack<Integer> tempStack = new Stack<>();

    public void enqueue(int value) {
        mainStack.push(value);
    }

    public int dequeue() {
        if (tempStack.isEmpty()) {
            while (!mainStack.isEmpty()) {
                tempStack.push(mainStack.pop());
            }
        }
        return tempStack.pop();
    }

    public static void main(String[] args) {
        StackQueueEnqueueFriendly queue = new StackQueueEnqueueFriendly();

        queue.enqueue(100);
        queue.enqueue(200);

        System.out.println("Dequeue: " + queue.dequeue());
    }
}