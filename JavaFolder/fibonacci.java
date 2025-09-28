public class fibonacci {
    public static void main(String[] args) {
        int n =8;
        int prev =0, fib =1;

        System.out.print(prev + " " + fib+" ");

        for(int i=2; i<n; i++){
            int nextFib = prev + fib;
            System.out.print(nextFib + " ");
            prev = fib ;
            fib = nextFib; 
        }

        
    }
}
