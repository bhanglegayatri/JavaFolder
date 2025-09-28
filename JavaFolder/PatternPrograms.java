import java.util.Scanner;

public class PatternPrograms {
    public static void main(String args[]){
        // Input the number of rows for the pattern
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // upper half of the pattern
        for (int row = 1; row <= n; row++)                  // Loop for iterating through rows
        {
            for (int space = 1; space <= (n-row); space++) {     // loop for printing spaces
                System.out.print("  ");
            }
            for (int star = 1; star <= (row*2)-1; star++) {       // loop for pronting stars
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower half of the pattern
        for (int row = n-1; row >= 1; row--) {
            for (int space = 1; space <= n-row ; space++) {
                System.out.print("  ");
            }
             for (int star = 1; star <= (row*2)-1; star++) {       // loop for pronting stars
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();  // Close the scanner to prevent resource leaks
    }
}
