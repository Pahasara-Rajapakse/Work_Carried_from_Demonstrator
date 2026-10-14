package Dequeue;

public class DequeueHeader {
    public int[] Dequeue;
    public int maxSize;
    public int count;
    public int front;
    public int back;

    public DequeueHeader(int size){
        this.maxSize = size;
        this.Dequeue = new int[maxSize];
        this.count = 0;
        this.front = 0;
        this.back = 0;

    }

    boolean isDequeueEmpty(){
        return count == 0;
    }

    boolean isDequeueFull(){
        return count == maxSize;
    }

    public int appendFront(){
        if(this.isDequeueFull()){
            System.out.println("Dequeue is full");
            System.exit(1);
            return 0;

        else{

            }
        }
    }
}
