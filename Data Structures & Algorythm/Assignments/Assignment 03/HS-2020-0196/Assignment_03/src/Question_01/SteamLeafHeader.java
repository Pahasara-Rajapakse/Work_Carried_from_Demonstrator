package Question_01;

public class SteamLeafHeader {
    public SteamLeafArray[] steamLeaf;
    public int maxSize;
    public int position;

    public SteamLeafHeader(int size){
        this.maxSize = size;
        this.steamLeaf = new SteamLeafArray[this.maxSize];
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

    public void insertLast(SteamLeafArray data){
        if(this.isListFull()){
            System.out.println("This list is full...");
            System.exit(1);
        }else{
            this.steamLeaf[++this.position] = data;
            System.out.println("Inserted...\n");
        }
    }

    public void insertList(int p, SteamLeafArray element){
        if(this.isListFull()){
            System.out.println("This list is full..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            for(int a = this.listSize(); a > p; a--){
                this.steamLeaf[a] = this.steamLeaf[a-1];
            }
            this.steamLeaf[p] = element;
            this.position += 1;
        }
    }

    public SteamLeafArray deleteList(int p){
        if(this.IsListEmpty()){
            System.out.println("This list is empty..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            SteamLeafArray deleteItem = this.steamLeaf[p];
            for(int a = p; a < this.listSize(); a++){
                this.steamLeaf[a] = this.steamLeaf[a+1];
            }
            this.position -= 1;
            return deleteItem;
        }
        return null;
    }

    public void replaceList(int p, SteamLeafArray element){
        if(this.isListFull()){
            System.out.println("This list is full..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            this.steamLeaf[p] = element;
        }
    }

    public SteamLeafArray retrieveList(int p){
        if(this.isListFull()){
            System.out.println("This list is full..");
            System.exit(1);
        }else if (p < 0 || p > this.listSize()){
            System.out.println("The given position is out of boundary..");
            System.exit(1);
        }else{
            System.out.print("The given position value is : ");
            return this.steamLeaf[p];
        }
        return null;
    }

    public void traversalList(){
        System.out.println("Steam   |    Leaf");
        System.out.println("--------|--------");
        int currentStem = -1;
        for (SteamLeafArray number : this.steamLeaf) {
            if (number.steam != currentStem) {
                if (currentStem != -1) {
                    System.out.println();
                }
                System.out.print(number.steam + "       |    ");
                currentStem = number.steam;
            }
            System.out.print(number.leaf + ", ");
        }
        System.out.println();
    }

}