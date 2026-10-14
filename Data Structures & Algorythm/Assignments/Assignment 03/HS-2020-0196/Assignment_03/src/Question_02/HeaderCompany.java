package Question_02;

import java.util.Arrays;

public class HeaderCompany {
    public Product[] ProductArray;
    public int maxSize;
    public int position;

    public HeaderCompany(int size){
        this.maxSize = size;
        this.ProductArray = new Product[this.maxSize];
        this.position = -1;
    }

    boolean IsListEmpty(){
        return this.position == -1;
    }

    boolean isListFull(){
        return this.position == (this.maxSize-1);
    }

    public int listSize(){
        return this.position + 1;
    }

    public void insertLast(Product data){
        if(this.isListFull()){
            System.out.println("This list is full...");
            System.exit(1);
        }else{
            this.ProductArray[++this.position] = data;
            System.out.println("Inserted...\n");
        }
    }

    public void insertList(int p, Product element){
        if(this.isListFull()){
            System.out.println("This list is full..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            for(int a = this.listSize(); a > p; a--){
                this.ProductArray[a] = this.ProductArray[a-1];
            }
            this.ProductArray[p] = element;
            this.position += 1;
        }
    }

    public Product deleteList(int p){
        if(this.IsListEmpty()){
            System.out.println("This list is empty..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            Product deleteItem = this.ProductArray[p];
            for(int a = 3; a < 4; a++){
                this.ProductArray[a] = this.ProductArray[a+1];
            }
            this.position -= 1;
            return deleteItem;
        }
        return null;
    }

    public void replaceList(int p, Product element){
        if(this.isListFull()){
            System.out.println("This list is full..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            this.ProductArray[p] = element;
        }
    }

    public Product retrieveList(int p){
        if(this.isListFull()){
            System.out.println("This list is full..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            System.out.print("The given position value is : ");
            return this.ProductArray[p];
        }
        return null;
    }

    public void traversalList() {
        for(int a = 0; a < this.listSize(); a++){
            System.out.println(Arrays.toString(this.ProductArray));
        }

    }


}
