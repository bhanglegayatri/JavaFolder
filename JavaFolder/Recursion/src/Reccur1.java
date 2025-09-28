// Program to print 1 to n
public class Reccur1 {

    private static void printNum(int num, int count){
        // Base case
        if(count == 0)
            return;

        System.out.println(num);
        printNum(num+1, count-1);
    }
    public static void main(String[] args) {
        printNum(1, 5);
    }
}
