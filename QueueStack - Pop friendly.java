import java.util.LinkedList;
import java.util.Queue;

public class QueueStackPopFriendly {
    Queue<Integer> mainQueue = new LinkedList<>();
    Queue<Integer> tempQueue = new LinkedList<>();

    public void push(int value) {
        tempQueue.add(value);
        while (!mainQueue.isEmpty()) {
            tempQueue.add(mainQueue.remove());
        }
        Queue<Integer> swapQueue = mainQueue;
        mainQueue = tempQueue;
        tempQueue = swapQueue;
    }

    public int pop() {
        return mainQueue.remove();
    }

    public static void main(String[] args) {
        QueueStackPopFriendly stack = new QueueStackPopFriendly();

        stack.push(10);
        stack.push(20);

        System.out.println("Before: " + stack.mainQueue);
        System.out.println("Pop: " + stack.pop());
        System.out.println("After: " + stack.mainQueue);
    }
}