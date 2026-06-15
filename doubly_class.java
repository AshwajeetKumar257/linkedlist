class ListNode{
     int val;
     ListNode next;
     ListNode prev;
    
    ListNode(int val){
        this.val=val;
    }
}
class dll{
    ListNode head;
    ListNode tail;
    int size;
    void addathead(int val){
        ListNode temp=new ListNode(val);
        if(head==null) head=tail=temp;
        else{
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
        size++;
    }
    void addattail(int val){
        ListNode temp=new ListNode(val);
        if(head==null) head=tail=temp;
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    void deleteathead(){
         if(size==1){
            head=tail=null;
            size--;
        }
        else if(head==null){
            System.out.println("list is empty");
        }
        else{
            head=head.next;
            head.prev=null;
            size--;
        }
    }
    void deleteattail(){
           if(size==1){
            head=tail=null;
            size--;
        }
        else if(head==null){
            System.out.println("list is empty");
        }
        else{
           tail=tail.prev;
            tail.next=null;
            size--;
        }
    }
    void display(){
        ListNode temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
            System.out.println();
    }
       void displayreverse(){
        ListNode temp=tail;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
            System.out.println();
    }
    void addatindex(int idx,int val){
        if(idx<0  || idx>size) {
            System.out.print("invalid index");
            return;
        }
        if(idx==size)  {
            addattail(val);
            return;
        }
        if(idx==0){ 
            addathead(val);
            return;
        }

        ListNode newnode=new ListNode(val);
        ListNode temp=head;
        for(int i=0;i<idx-1;i++){
            temp=temp.next;
        }
        newnode.next=temp.next;
        temp.next=newnode;
        newnode.prev=temp;
        newnode.next.prev=newnode;
        size++;
    }
    void deleteatindex(int idx){
        if(idx<0  || idx>size) {
            System.out.print("invalid index");
            return;
        }
        if(idx==0){
            deleteathead();
            return ;
        }
        if(idx==size){
            deleteattail();
            return;
        }
        ListNode temp=head;
        for(int i=0;i<idx-1;i++){
            temp=temp.next;
        }
        temp.next.next.prev=temp;
        temp.next=temp.next.next;
    }
}
public class doubly_class {
    public static void main(String[] args) {
        dll list= new dll();
        list.addathead(10);
        list.addathead(104);
        list.addathead(30);
        list.addathead(550);
        list.addathead(188);
        list.addathead(1080);
        list.display();
        list.addattail(444);
        list.addattail(666);
        list.addattail(666);
        list.display();
        list.deleteathead();
        list.display();
        list.deleteattail();
        list.display();
        list.addatindex(0,888);
        list.display();
        list.deleteatindex(0);
        list.display();

    }
}
