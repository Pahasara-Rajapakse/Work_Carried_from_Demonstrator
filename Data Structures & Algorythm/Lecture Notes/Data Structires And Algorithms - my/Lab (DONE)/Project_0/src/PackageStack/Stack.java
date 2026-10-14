package PackageStack;

public class Stack {
    private int top;
    private final int[] numberArray;
    private final int maxSize;

    // Create stack.
    public Stack(int size){
        this.maxSize = size;
        this.numberArray = new int[this.maxSize];
        this.top = -1;
    }

    // Check the stack is empty or not.
    boolean IsStackEmpty(){
        return (top == -1);
    }

    //Check the stack is full or not.
    boolean IsStackFull(){
        return (top == this.maxSize - 1);
    }

    //Push an element into the stack.
     public void push(int number){
        if(this.IsStackFull()){
            System.out.println("Stack is full");
            System.exit(1);
        }else{
            System.out.println("Inserting : "+number);
            numberArray[++top] = number;
        }
    }

    //Pop an element from the stack.
    public void pop(){
        if(this.IsStackEmpty()){
            System.out.println("Stack is empty");
            System.exit(1);
        } else {
            System.out.println("Popping number: " + numberArray[top--]);
        }
    }

    //Display Stack.
    public void getStack(){
        if(this.IsStackEmpty()){
            System.out.println("Stack is empty");
        } else {
            System.out.println("Stack elements are:");
            for(int a = 0; a <= top; a++){
                System.out.println(numberArray[a]);
            }
        }
    }

}
