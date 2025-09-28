package JavaCollections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListProg {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        // Add element in an arraylist
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);

        // print array list using simple sysout stmt
        System.out.println(list);

        // display arraylist using for loop
        System.out.println("Display arraylist using for loop ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }

        // using for each loop
        System.out.println("\nDisplay arraylist using for eadh ");
        for (int lst : list) {
            System.out.print(lst+ " ");
        }

        System.out.println("\nDisplay arraylist using Itereator ");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println("iterator "+ it.next());
        }


        // remove an element - (Arraylist is 0 based index)
        list.remove(3);
        System.out.println(list);

        System.out.println(list.contains(50));
    }

}
