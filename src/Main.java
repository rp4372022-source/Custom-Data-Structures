import customDataStructures.CustomStack;

public class Main {
    public static void main(String[] args) {
        CustomStack stack = new CustomStack(5);
        stack.push(100);
        stack.push(100);

        stack.display();
    }
}