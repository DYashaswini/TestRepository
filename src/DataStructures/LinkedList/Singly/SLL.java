package DataStructures.LinkedList.Singly;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class SLL {
    Node head;

    SLL() {
        head = null;
    }

    void insertAtHead(int val) {
        Node n = new Node(val);
        n.next = head;
        head = n;
    }

    void insertAtTail(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
    }
    // to get size of ll
    int getSizeLL(){
        int size = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            size ++;
        }
        return size;
    }
    void insertAtPosition(int val, int pos) {
        Node n = new Node(val);
        int sizeLL = getSizeLL();
        if(pos < 0 || pos > sizeLL){
            System.out.println("Invalid size");
        }
        else if(pos == 0){
            n.next = head;
            head = n;
            return;
        }
        else {
            Node temp = head;
            while(--pos > 0){
                temp = temp.next;
            }
            n.next = temp.next;
            temp.next = n;
        }
    }
    void printLL() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

class DriverCode {
    public static void main(String[] args) {
        SLL obj = new SLL();
        obj.insertAtHead(10);
        obj.insertAtHead(20);
        obj.insertAtTail(30);
        obj.printLL();
        obj.insertAtTail(50);
        obj.printLL();
        obj.insertAtPosition(100, 1);
        obj.printLL();
    }
} 