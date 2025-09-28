package JavaCollections;

import java.util.LinkedList;
import java.util.Queue;

public class LearnLinkedListQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        // Add an element in queue
        queue.offer(23);
        queue.offer(12);
        queue.offer(45);
        queue.offer(13);

        // print queue
        System.out.println(queue);

        // first element (that to be removed- front end)
        System.out.println(queue.poll());

        //return top an element
        System.out.println(queue.peek());
        System.out.println(queue);
    }

}
