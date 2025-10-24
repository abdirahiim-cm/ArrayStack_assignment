import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack<T> {
    // Default capacity of the stack
    private static final int DEFAULT_CAPACITY = 3;
    private int top;
    private T[] stack;

    // No-argument constructor
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor with initial capacity
    public ArrayStack(int initialCapacity) {
        top = 0;
        stack = (T[]) new Object[initialCapacity];
    }

    // Push method: adds an element to the stack
    public void push(T element) {
        if (size() == stack.length) {
            expand();
        }
        stack[top] = element;
        top++;
    }

    // Expand method: doubles the size of the array
    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    // Pop method: removes and returns the top element
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        top--;
        T element = stack[top];
        stack[top] = null; // remove reference
        return element;
    }

    // Peek method: returns the top element without removing it
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top - 1];
    }

    // isEmpty method: checks if stack is empty
    public boolean isEmpty() {
        return top == 0;
    }

    // size method: returns the number of elements in stack
    public int size() {
        return top;
    }

    // Display method: prints all elements in the stack
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack elements:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i]);
        }
        System.out.println();
    }
}













