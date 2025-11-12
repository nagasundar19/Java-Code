public class link2 {
    public static void main(String[] args){
        LinkedList ls = new LinkedList();
        ls.insertionatend(10);
        ls.insertionatend(20);
        ls.insertionatend(30);
        ls.insertionatend(40);
        ls.insertionatend(70);
        ls.insertionatpos(80, 4);
        System.out.println("Before Deletion:");
        ls.display();

        ls.deletionatpos(4);  // deleting element at position 4
        System.out.println("After Deletion at Position 4:");
        ls.display();
    } 
}

class Node {
    int data;
    Node next;
    public Node(int data){
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    public void insertionatend(int data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void insertionatpos(int data, int pos){
        Node newNode = new Node(data);
        if (pos == 1) {
            newNode.next = head;
            head = newNode;
        } else {
            Node temp = head;
            for (int i = 1; i < pos - 1 && temp != null; i++) {
                temp = temp.next;
            }
            if (temp == null || temp.next == null && pos != 2) {
                System.out.println("Position out of range");
            } else {
                newNode.next = temp.next;
                temp.next = newNode;
            }
        }
    }

    public void deletionatstart(){
        if (head != null) {
            Node temp = head;
            head = head.next;
            temp.next = null;
        }
    }

    public void deletionatend(){
        if (head == null || head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
    }

    public void deletionatpos(int pos){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (pos == 1) {
            Node temp = head;
            head = head.next;
            temp.next = null;
        } else {
            Node temp = head;
            for (int i = 1; i < pos - 1 && temp != null; i++) {
                temp = temp.next;
            }
            if (temp == null || temp.next == null) {
                System.out.println("Position out of range");
            } else {
                Node del = temp.next;
                temp.next = del.next;
                del.next = null;
            }
        }
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

