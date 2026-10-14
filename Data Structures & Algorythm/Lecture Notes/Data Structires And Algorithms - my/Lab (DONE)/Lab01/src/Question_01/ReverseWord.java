package Question_01;

public class ReverseWord {
    public char[] ReverseWord;
    public int top;
    public int maxSize;

    public ReverseWord(int size){
        this.maxSize = size;
        this.ReverseWord = new char[maxSize];
        this.top = -1;
    }

    public boolean isStackEmpty(){
        return this.top == -1;
    }

    public boolean isStackFull(){
        return this.top == this.maxSize - 1;
    }

    public void push(char letter){
        if(this.isStackFull()){
            System.out.println("\nStack is full.\n");
        }else{
            this.ReverseWord[++top] = letter;
        }
    }

    public char pop(){
        if(this.isStackEmpty()){
            System.out.println("\nStack is Empty.");
            return 0;
        }else{
            return this.ReverseWord[top--];
        }
    }
}
