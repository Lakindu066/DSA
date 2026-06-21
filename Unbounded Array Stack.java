public class UnboundedArrayStack {
    int[] stackArray = new int[4];
    int stackTop = 0;

    public void push(int value) {
        if (stackTop == stackArray.length) {
            resize(stackArray.length * 2);
        }
        stackArray[stackTop++] = value;
    }

    public int pop() {
        int removedValue = stackArray[--stackTop];
        if (stackTop > 0 && stackTop <= stackArray.length / 4) {
            resize(stackArray.length / 2);
        }
        return removedValue;
    }

    private void resize(int newSize) {
        int[] resizedArray = new int[newSize];
        for (int index = 0; index < stackTop; index++) {
            resizedArray[index] = stackArray[index];
        }
        stackArray = resizedArray;
    }

    public static void main(String[] args) {
        UnboundedArrayStack stack = new UnboundedArrayStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println("Pop: " + stack.pop());
    }
}