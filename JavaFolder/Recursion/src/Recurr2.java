// Program to print n to 1
public class Recurr2 {
    private static void printRevNum(int num, int count){
        if(count == 0)
            return;
        System.out.println(count);
        printRevNum(num +1, count -1);
    }
    public static void main(String[] args) {
        printRevNum(1, 5);
    }
}
