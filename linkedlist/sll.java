class Node {
    int data;
    Node next;

    Node(int data) {
        this.data=data;
        this.next=null;
    }
}

class LinkedList {
    Node head;

    LinkedList() {
        head=null;
    }

    // Add at head
    void addHead(int data) {
        Node temp=new Node(data);
        temp.next=head;
        head=temp;
    }

    // Add at end
    void addEnd(int data) {
        Node temp=new Node(data);

        if(head==null) {
            head=temp;
            return;
        }

        Node curr=head;
        while(curr.next!=null) {
            curr=curr.next;
        }

        curr.next=temp;
    }

    // Add at position k (0-based indexing)
    void addK(int data,int k) {
        if(k<0) {
            return;
        }

        if(k==0) {
            addHead(data);
            return;
        }

        Node curr=head;

        for(int i=0;i<k-1 && curr!=null;i++) {
            curr=curr.next;
        }

        if(curr==null) {
            System.out.println("Invalid position");
            return;
        }

        Node temp=new Node(data);
        temp.next=curr.next;
        curr.next=temp;
    }

    // Delete at start
    void delHead() {
        if(head==null) {
            return;
        }

        head=head.next;
    }

    // Delete at end
    void delEnd() {
        if(head==null) {
            return;
        }

        if(head.next==null) {
            head=null;
            return;
        }

        Node curr=head;

        while(curr.next.next!=null) {
            curr=curr.next;
        }

        curr.next=null;
    }

    // Delete at position k (0-based indexing)
    void delK(int k) {
        if(k<0 || head==null) {
            return;
        }

        if(k==0) {
            delHead();
            return;
        }

        Node curr=head;

        for(int i=0;i<k-1 && curr.next!=null;i++) {
            curr=curr.next;
        }

        if(curr.next==null) {
            System.out.println("Invalid position");
            return;
        }

        curr.next=curr.next.next;
    }

    // Print all elements
    void print() {
        Node curr=head;

        while(curr!=null) {
            System.out.print(curr.data+" -> ");
            curr=curr.next;
        }

        System.out.println("null");
    }
}

public class sll {
    public static void main(String[] args) {
        LinkedList ll=new LinkedList();

        ll.addHead(30);
        ll.addHead(20);
        ll.addHead(10);

        ll.addEnd(40);
        ll.addEnd(50);

        ll.print();

        ll.addK(35,3);
        ll.print();

        ll.delHead();
        ll.print();

        ll.delEnd();
        ll.print();

        ll.delK(2);
        ll.print();
    }
}
