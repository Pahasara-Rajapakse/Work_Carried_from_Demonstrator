public class Stack {
    private Node top;
    private int no_ele;
    public Stack() {
        this.top = null;
        this.no_ele = 0;
    }

    public  boolean IsStackEmpty()
    {

        return  top == null;
    }

    public void peek()
    {
        // check for an empty stack
        if ( IsStackEmpty()) {
            System.out.println("The stack is empty");
        }else{
            System.out.println(top.entry);
        }
    }

    public int pop() {
        if (top == null) {
            System.out.print("\n Stack is empty");
            return 0;
        }
        else {
            int element = top.entry;
            this. no_ele-= 1;
            this.top = this.top.next;
            return element;
        }
    }

    public void push(int x) {
        Node node = new Node();
        if (node == null) {
            System.out.println("Heap Overflow");
        }
        else{
            System.out.println("Inserting " + x);
            node.entry = x;
            node.next = top;
            top = node;
            this. no_ele += 1;
        }
    }
}
