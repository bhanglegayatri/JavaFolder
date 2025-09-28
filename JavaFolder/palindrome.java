import java.util.Scanner;

public class palindrome {

    // Function to check if a number is a palindrome
    private static boolean isPalindromeNum(int num){
        int temp = num;
        int rev = 0, rem;

        while(num > 0){
            rem = num % 10;
            rev = (rev * 10) + rem;
            num = num / 10;
        }
        
        return temp == rev;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is a palindrome: ");
        int num = sc.nextInt();

        if(isPalindromeNum(num)){
            System.out.println((num + " is a palindrome number"));
        }
        else{
            System.out.println(num + " is not a palindrome number");
        }

        sc.close();  // Close the scanner to prevent resource leaks
    }
}
