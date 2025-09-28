package queuePkg;

public class QueueImpl {
    public int front;
    public int rear;
    public int capacity;
    public int[] queue;

    QueueImpl() {
        this.front = 0;
        this.rear = 0;
        this.capacity = 10;
        this.queue = new int[capacity];
    }

    public Boolean isFull() {
        return rear == capacity;
    }

    public Boolean isEmpty() {
        return front == rear;
    }

    public void enqueue(int data) {
        if (isFull()) {
            return ;
        }
        if (isEmpty()) {
            rear++;
            front++;
            queue[rear] = data;
        } else {
            rear = (rear + 1) % capacity;
            queue[rear] = data;
        }

    }

    public static void main(String[] args) {
        QueueImpl queue = new QueueImpl();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);
        queue.enqueue(70);
        // queue.enqueue(80);
        // queue.enqueue(90);
        // queue.enqueue(100);

        System.out.println("Queue is full: " + queue.isFull());
        System.out.println("Queue is empty: " + queue.isEmpty());

        for (int i = 1; i < queue.capacity; i++) {
            System.out.print(queue.queue[i] + " ");
        }
    }
}
