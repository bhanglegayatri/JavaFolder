public class Fibbonnaci {
    private static int fibb(int num) {
        int i=0;
        if (num == 0 || num == 1) {
            return num;
        }
        fibb(num+i);
        i++;
        return num;
    }
    public static void main(String[] args) {
        fibb(4);
    }

}
