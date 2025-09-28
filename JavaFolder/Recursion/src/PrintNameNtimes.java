public class PrintNameNtimes {

    private static void solution(String name,int n){
        // int i=0;
        if(n == 0)
            return;

        solution(name, n-1);
        System.out.println(name+n);
        // i++;
    } 

    public static void main(String[] args) {
        solution("Figo", 5);
    }

}
