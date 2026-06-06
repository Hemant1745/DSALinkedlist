public class linklist {

    static class Node {
        int data;
        Node next;

        Node(int d) {
            this.data = d;
            this.next = null;
        }
    }

    static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    static Node addList(Node head1, Node head2) {

        if (head1 == null) return head2;
        if (head2 == null) return head1;

        Node temp1 = reverse(head1);
        Node temp2 = reverse(head2);

        int carry = 0;

        Node res = new Node(-1); // dummy node

        while (temp1 != null || temp2 != null || carry != 0) {

            int sum = carry;

            if (temp1 != null) {
                sum += temp1.data;
                temp1 = temp1.next;
            }

            if (temp2 != null) {
                sum += temp2.data;
                temp2 = temp2.next;
            }

            carry = sum / 10;

            Node newNode = new Node(sum % 10);

            // Insert at front
            newNode.next = res.next;
            res.next = newNode;
        }

        return res.next;
    }

    public static void main(String[] args) {

        Node head1 = new Node(7);
        head1.next = new Node(4);
        head1.next.next = new Node(3);

        Node head2 = new Node(6);
        head2.next = new Node(8);
        head2.next.next = new Node(9);

        Node head3 = addList(head1, head2);

        System.out.println("First List:");
        printList(head1);

        System.out.println("Second List:");
        printList(head2);

        System.out.println("Sum List:");
        printList(head3);
    }
}