public class Tester {
    public static void main(String[] args) {
        // Stack of Strings instead of Integers
        ArrayStack<String> words = new ArrayStack<>(2);

        System.out.println("Pushing elements...");
        words.push("Apple");
        words.push("Banana");
        words.push("Cherry");

        words.display();

        System.out.println("-----------------------");
        String removed = words.pop();
        System.out.println("Removed element: " + removed);
        System.out.println("Top element now: " + words.peek());
        System.out.println("Current stack size: " + words.size());
        System.out.println("Is stack empty? " + words.isEmpty());
    }
}













