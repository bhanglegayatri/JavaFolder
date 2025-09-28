package stackpkg;

public class StackImpl {
    public int top;
    public int capacity;
    public int[] stack;

    StackImpl() {
        this.top = -1;
        this.capacity = 10;
        this.stack = new int[capacity];
    }

    public boolean isEmpty() {
        if (top == -1)
            return true;
        else
            return false;

    }

    public boolean isFull() {
        if (top == capacity - 1)
            return true;
        else
            return false;
    }

    public void push(int data) {
        if (isFull())
            System.out.println("Stack is full, Cannot add an element");
        else {
            top++;
            stack[top] = data;
        }
    }

    public int pop() {
        if (isEmpty())
            return -1;
        else {
            int poppedElement = stack[top];
            top--;
            return stack[poppedElement];
        }
    }

    public int top() {
        if (isEmpty())
            return -1;
        else
            return stack[top];
    }

    public int size() {
        if (isEmpty())
            return -1;
        else {
            return top+1;
        }
    }

    public static void main(String args[]) {
        StackImpl stk = new StackImpl();
        System.out.println(stk.pop());
        stk.push(11);
        stk.push(5);
        stk.push(3);
        System.out.println(stk.top());
        stk.pop();
        stk.top();
        System.out.println(stk.size());
        stk.pop();
        stk.top();
        stk.push(1);
        System.out.println(stk.size());
        stk.push(9);
        stk.pop();
        stk.push(2);
        System.out.println(stk.top());
    }
}
