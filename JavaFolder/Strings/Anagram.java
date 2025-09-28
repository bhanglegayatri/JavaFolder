package Strings;
import java.util.*;
public class Anagram {
    public static String sortString(String str){
        char ch[] = str.toCharArray();
        Arrays.sort(ch);

        return new String(ch);
    }

    public static boolean isAnagram(String str1, String str2) {
        //Your code goes here
        if(str1.length() != str2.length()){
            return false;
        }

        str1 = sortString(str1);
        str2 = sortString(str2);

        for(int i =0; i<str1.length(); i++){

            if(str1.charAt(i) != str2.charAt(i))
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        String str1 =  "vcnjqdbuga";
        String str2 =  "acnjqdbugv";

        // acnjqdbugv

        if (isAnagram(str1, str2)) {
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }


    }

}