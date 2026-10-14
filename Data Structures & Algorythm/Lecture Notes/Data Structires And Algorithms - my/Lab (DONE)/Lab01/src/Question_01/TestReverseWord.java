package Question_01;

import java.util.Scanner;

public class TestReverseWord {
    public static void main(String[] args){
        Scanner object = new Scanner(System.in);

        System.out.println("Enter Word : ");
        String newWord = object.nextLine();

        ReverseWord word = new ReverseWord(newWord.length());

        for(int a = 0; a < newWord.length(); a++){
            word.push(newWord.charAt(a));
        }

        if(word.isStackEmpty()){
            System.out.println("THIS STACK IS EMPTY");
        }else{
            System.out.println("THIS STACK IS NOT EMPTY");
        }

        StringBuilder rWord = new StringBuilder();

        while(!word.isStackEmpty()){
            rWord.append(word.pop());
        }

        System.out.println("Reverse word is : " + rWord.toString());

    }
}
