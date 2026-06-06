public class Main {

    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static Node addAtHead(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        return newNode;
    }
    static  Node addAtTail(Node head, int value) {
        Node newNode = new Node(value);
        if (head == null) {
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }
    static Node addAtPos(Node head, int value, int pos) {
        if (pos == 1) {
            return addAtHead(head, value);
        }
        Node newNode = new Node(value);
        Node temp = head;
        for (int i = 0; i < pos - 2 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Invalid Position");
            return head;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }

    static Node deleteAtHead(Node head) {
        if (head == null) {
            return null;
        }

        return head.next;
    }

    static Node deleteAtTail(Node head) {
        if (head == null || head.next == null) {
            return null;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }
    static void display(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    static Node findMiddle(Node head) {
        if (head == null) {
            return null;

        }
        Node turtle = head;
        Node rabbit = head.next;
        while (rabbit.next != null && rabbit.next.next != null) {
            turtle = turtle.next;
            rabbit = rabbit.next.next;
        }
        return turtle ;
    }
    public static void main(String[] args) {
        Node head = null;
        head = addAtHead(head, 20);
        head = addAtHead(head, 10);
        head = addAtTail(head, 30);
        head = addAtTail(head, 40);
        System.out.println("Original List:");
        display(head);
        head = addAtPos(head, 25, 3);
        System.out.println("After Insertion at Position 3:");
        display(head);
        head = deleteAtHead(head);
        System.out.println("After Delete Head:");
        display(head);
        head = deleteAtTail(head);
        System.out.println("After Delete Tail:");
        display(head);
        Node middle = findMiddle(head);
        System.out.println("After Find Middle:");
        display(head);
    }
}
