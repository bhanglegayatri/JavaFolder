package Strings;
public class BasicFucn {
    public static void main(String[] args) {
        // length func
        String str = new String("Hello, I am Gayatri");
        String s1 = "hello";
        s1 = "   Hello  ";
        String s2  = "Hello there!";
        System.out.println(str.length());
        System.out.println(str.charAt(5));
        System.out.println(str.substring(0, 9));
        System.out.println(str.indexOf("a"));
        System.out.println(str.lastIndexOf("a"));
        System.out.println(s1.equals(s1));
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s1.compareTo(s2));
        // System.out.println(s1.trim());
        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.replace('H', 'T'));
        System.out.println(s1.replaceAll(s2, s1));
        
        // split function
        String arr[] = str.split(" ");
        for(String s: arr){
            System.out.println(s);
        }

    }
}
