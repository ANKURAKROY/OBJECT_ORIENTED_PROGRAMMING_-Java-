import java.util.ArrayList;

class GenericStack<T> implements StackInterface<T> {

    private ArrayList<T> stack;

    public GenericStack() {
        stack = new ArrayList<>();
    }

    @Override
    public void push(T item) {
        stack.add(item);
        System.out.println("Element pushed successfully!");
    }

    @Override
    public T pop() {

        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }

        return stack.remove(stack.size() - 1);
    }

    @Override
    public T peek() {

        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }

        return stack.get(stack.size() - 1);
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public int size() {
        return stack.size();
    }

    @Override
    public void display() {

        if (isEmpty()) {
            System.out.println("Stack is empty!");
        } else {
            System.out.println("Stack elements: " + stack);
        }
    }
}

