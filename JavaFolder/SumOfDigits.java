public class SumOfDigits {
    // Function to calculate the sum of digits of a number
    private static int FuncSumOfDigits(int num){
        int sum =0;

        while(num > 0){
            int rem = num % 10;
            sum += rem;
            num = num / 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int n =456;
        System.out.println("The sum of digits of " + n + " is: " + FuncSumOfDigits(n));
    }
    
}