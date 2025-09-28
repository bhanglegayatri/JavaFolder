package Strings;

// import java.util.Stack;

public class ReverseString {
    public static String solution(String str) {
        int i = 0, j = str.length()-1;
        char[] newStr = str.toCharArray();

        while (i < j) {
            char temp = newStr[i];
            newStr[i] = newStr[j];
            newStr[j] = temp;

            i++;
            j--;
        }

        str = new String(newStr);
        return str;
    }
    
    public static String reverseStrBuilder(String str){
        StringBuilder reversedString = new StringBuilder(str);
        return reversedString.reverse().toString();
    }
    public static void main(String[] args) {
        String str = "Hello World";
        System.out.println(solution(str));
        System.out.println(reverseStrBuilder(str));
    }
}


/*
 * 
 * int i = 0, j = str.length()-1;
        char[] newStr = str.toCharArray();

        while (i < j) {
            char temp = newStr[i];
            newStr[i] = newStr[j];
            newStr[j] = temp;

            i++;
            j--;
        }

        str = new String(newStr);
 * 
 */

/*
 * 
 * Stack<Character> st = new Stack<>();

       for (char ch : str.toCharArray()) {
            st.push(ch);
       }
       StringBuilder reveredString = new StringBuilder();
       while (!st.isEmpty()) {
            reveredString.append(st.pop());
       }
        return reveredString.toString();
 * 
 */