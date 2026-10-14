package Question_01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class TestSteamLeaf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<SteamLeafArray> tempArray = new ArrayList<>();

        System.out.println("Enter values (enter a negative number to stop):");

        while (true) {
            System.out.print("Insert value: ");
            int number = scanner.nextInt();

            if (number < 0) {
                break;
            }

            SteamLeafArray array = new SteamLeafArray();
            array.steam = number / 10;
            array.leaf = number % 10;
            tempArray.add(array);
            System.out.println("Inserted...");
        }

        // Sort the tempArray.
        Collections.sort(tempArray, (a, b) -> {
            if (a.steam != b.steam) {
                return a.steam - b.steam;
            } else {
                return a.leaf - b.leaf;
            }
        });

        int size = tempArray.size();
        SteamLeafHeader steamLeaf = new SteamLeafHeader(size);

        for (SteamLeafArray array : tempArray) {
            steamLeaf.insertLast(array);
        }

        steamLeaf.traversalList();
        scanner.close();
    }
}
