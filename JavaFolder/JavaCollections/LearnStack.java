package JavaCollections;

import java.util.Stack;

public class LearnStack {
    public static void main(String[] args) {
        Stack<String> animals = new Stack<>();
        animals.push("monkey");         // adds element to top of the stack
        animals.push("lion");
        animals.push("Dog");
        animals.push("cat");

        System.out.println("Stack: "+animals);
        System.out.println("Top element: "+ animals.peek());  // returns top element 
        System.out.println("Remove top: "+animals.pop());       // removes top element
        System.out.println("Top element: "+ animals.peek());
        System.out.println("After pop: "+animals);
    }
}
