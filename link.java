public class link {
    public static void main(String[] args){
        LinkedList ls = new LinkedList();
        ls.insertionatend(10);
        ls.insertionatend(20);
        ls.insertionatend(30);
        ls.insertionatend(40);
        ls.insertionatend(70);
        ls.insertionatpos(80, 4);
        ls.display();
    } 
}
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
class LinkedList{
    Node head;

    public void insertionatend(int data){
        Node newnode = new Node(data);

        if(head == null){
            head = newnode;
            return;
        }
        Node temp;
        temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newnode;
    }

    public void insertionatstart(int data){
        Node newnode = new Node(data);

        if(head == null){
            head = newnode;
            return;
        }
        newnode.next = head;
        head=newnode;
    }

    public void insertionatpos(int data,int pos){
        Node newnode = new Node(data);
        if(head == null){
            head=newnode;
            return;
        }
        Node temp;
        temp=head;
        int i=1;
        while(temp.next!=null && i<=pos-1){
            temp=temp.next;
            i++;
        }
        newnode.next = temp.next;
        temp.next = newnode;
    }

    public void display(){
        Node temp;
        temp = head;
        while(temp.next!=null){
            System.out.print(temp.data + "->");
            temp=temp.next;
        }
        System.out.println();
    }
}