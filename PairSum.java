import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();


        int[] numbers = new int[size];


        System.out.println("\nEnter the array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + i + ": ");
            numbers[i] = input.nextInt();
        }


        System.out.print("\nEnter the target sum: ");
        int target = input.nextInt();


        boolean pairFound = false;

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {

                if (numbers[i] + numbers[j] == target) {
                    System.out.println("\n===== MATCH FOUND =====");
                    System.out.println("Index 1 : " + i);
                    System.out.println("Value 1 : " + numbers[i]);
                    System.out.println("Index 2 : " + j);
                    System.out.println("Value 2 : " + numbers[j]);
                    System.out.println("Equation: "
                            + numbers[i] + " + "
                            + numbers[j] + " = "
                            + target);

                    pairFound = true;
                    break; 
                }
            }

            if (pairFound) {
                break; 
            }
        }

        if (!pairFound) {
            System.out.println("\nNo pair of numbers exists whose sum equals "
                    + target + ".");
        }

        input.close();
    }
}
