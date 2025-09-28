import java.util.Scanner;

public class digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int last_digit = 0;
        int count = 0;

        // while(number != 0){
        //     // last_digit = number % 10;
        //     // System.out.print(last_digit);
        //     number = number / 10;
        //     count ++;
        // }
        count = (int) Math.log10(number) + 1;
        System.out.println("\n"+ count);
        sc.close();
    }
}
