//Read a Sentence After Reading an Integer
package Day3;

import java.util.Scanner;

public class Problem2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        sc.nextLine(); // Consume the leftover newline

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.println("\nInteger: " + number);
        System.out.println("Sentence: " + sentence);

        sc.close();
    }
}