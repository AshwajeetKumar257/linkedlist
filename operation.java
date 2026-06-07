class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        
    }
}

class LinkedList {
    Node head;
    Node tail;
    
    
    void addAtTail(int data) {
        Node temp = new Node(data);
        if (tail == null) {
            tail = head = temp;
        } else {
            tail.next = temp;
            tail = temp;
        }
        return;
    }
    
    void display() {
        if (head == null) return;
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();  // Added newline for cleaner output
        return;
    }
    void addAtHead(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = tail = temp;
        } else {
            temp.next = head;
            head = temp;
        }
        return;
    }
    void insertposition(int idx,int data){
        Node temp=head;
        Node tem1= new Node(data);
        for(int i=0;i<idx-1&&temp!=null;i++){
            temp=temp.next;
        }
        if(temp==null) System.out.println("invalid indx");
        tem1.next=temp.next;
        temp.next=tem1;
       
    }
    void deleteidx(int idx){
        Node temp=head;
        for(int i=0;i<idx-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        //if(idx==size -1) tail=temp;
    }

}

public class operation {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addAtTail(10);
        ll.addAtTail(30);
        ll.addAtTail(90);
        ll.addAtTail(220);
        ll.addAtTail(20);
        ll.display();  // Output: 10 30 90 220 20
        ll.addAtHead(555);
        ll.display();  // Output: 555 10 30 90 220 20
        ll. insertposition(2,444);
        ll.display(); 
        ll.deleteidx(6); 
        ll.display();

    }
}
