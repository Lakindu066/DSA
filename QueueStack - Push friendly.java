import java.util.LinkedList;
import java.util.Queue;

public class QueueStackPushFriendly {
    Queue<Integer> mainQueue = new LinkedList<>();
    Queue<Integer> tempQueue = new LinkedList<>();

    public void push(int value) {
        mainQueue.add(value);
    }

    public int pop() {
        while (mainQueue.size() > 1) {
            tempQueue.add(mainQueue.remove());
        }

        int removedValue = mainQueue.remove();

        Queue<Integer> swapQueue = mainQueue;
        mainQueue = tempQueue;
        tempQueue = swapQueue;

        return removedValue;
    }

    public static void main(String[] args) {
        QueueStackPushFriendly stack = new QueueStackPushFriendly();

        stack.push(3);
        stack.push(5);

        System.out.println("Before: " + stack.mainQueue);
        System.out.println("Pop: " + stack.pop());
        System.out.println("After: " + stack.mainQueue);
    }
}