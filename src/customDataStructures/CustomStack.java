package customDataStructures;

public class CustomStack {

    private int top;
    private int[] stack;
    private int size;

    public CustomStack(int size){
        if(size > 0) {
            this.size = size;
            stack = new int[this.size];
            top = -1;
        }
    }

    public void push(int element){
        if(top == size-1){
            System.out.println("Stack OverFlow");
        } else {
            stack[++top] = element;
        }
    }

    public void pop(){
        if(top == -1){
            System.out.println("Stack UnderFlow");
        } else {
            stack[top--] = 0;
        }
    }

    public int peek(){
        return top;
    }

    public void display(){
        for(int element : stack){
            System.out.print(element +", ");
        }
    }
}
