package PackageStack;
import java.util.Scanner;

public class TestStack {
    public static void main(String[] args) {

        // create stack object.
        Stack stack1 = new Stack(5);
        // create scanner object.
        Scanner object = new Scanner(System.in);
        // create temporary array to hold reverse digits of the entered number.
        int[] tempNumberArray = new int[5];

        // number variable hold the entered number.
        System.out.println("Enter a 5-digit number: ");
        int number = object.nextInt();

        // inside the loop use to remove last digit one by one from the entered number.
        if (number <= 99999 && number >= 0) {
            for (int a = 0; a < tempNumberArray.length; a++) {
                int digit = number % 10;
                tempNumberArray[a] = digit;
                number = number / 10;
            }

            // bellow loop use to push elements in correct order.
            for (int a = tempNumberArray.length - 1; a >= 0; a--) {
                stack1.push(tempNumberArray[a]);
            }
        } else {
            System.out.println("Entered number is not in range");
        }

        // display stack.
        stack1.getStack();

        //remove element from the stack.
        stack1.pop();

        // display stack.
        stack1.getStack();

        // close the scanner object.
        object.close();

    }
}