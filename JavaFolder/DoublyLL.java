class Node {
    int data;
    Node next;
    Node prev;

    Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }        
    Node(int data, Node next, Node prev){
        this.data = data;
        this.next = next;
        this.prev = next;
    }
}

public class DoublyLL {

    private static Node insertNodeAtHead(Node head, int data){
        if(head == null){
            head = new Node(data, null, null);
            return head;
        }
        if (head.next == null) {
            head = new Node(data, head.next, null);
            return head;
        }
        Node newHead = new Node(data, head.next, null);

        return newHead;
    }

    private static Node convert2DLL(int arr[]){
        if (arr.length == 0) {
            return null;
        }

        Node head = new Node(arr[0]);
        Node prevNode = head;

        for (int i = 1; i < arr.length; i++) {
            Node curr = new Node(arr[i]);
            prevNode.next = curr;
            curr.prev = prevNode;
            prevNode = curr;
        }
        return head;
    }

    private static Node ReverseDLL(Node head){
        if (head == null || head.next == null) {
            return null;
        }

        Node curr = head;
        Node temp = null;
        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev;
        }

        if (temp != null) {
            head = temp.prev;
        }

        return head;
    }
    
    private static void print(Node head) {
        Node curr = head;
        System.out.print("Null <-> ");
        while (curr != null) {
            System.out.print(curr.data+" <-> ");
            curr = curr.next;   
        }

        System.out.println("Null");
    }


    public static void main(String[] args) {
        int arr[] = {23, 45, 18, 34};
        Node head = convert2DLL(arr);
        head = ReverseDLL(head);
        head = insertNodeAtHead(head, 12);
        print(head);
        

    }
}
