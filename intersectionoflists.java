

public class intersectionoflists {
    public static void main(String[] args) {
        Node head1=new Node(3);
        head1.next=new Node(6);
        head1.next.next=new Node(9);
        head1.next.next.next=new Node(15);  
        head1.next.next.next.next=new Node(30);
        Node head2=new Node(10);
        head2.next=head1.next.next.next; //15
        Node t1=head1;
        Node t2=head2;
        int length1=0;
        int length2=0;
        for(int i=1;t1!=null;i++){
            length1++;
             t1=t1.next;
        }
        for(int i=1;t2!=null;i++){
            length2++;
            t2=t2.next;
        }
        int k;
         t1=head1;
         t2=head2;
        if(length1>length2) k=length1-length2;
        else k=length2-length1;
        if(length1>length2){
            for(int i=1;i<=k;i++){
                t1=t1.next;
            }
        }
        else{
            for(int i=1;i<=k;i++){
                t2=t2.next;
            }
        }
        while(t1!=t2){
            t1=t1.next;
            t2=t2.next;
        }
        System.out.println(t2.data);




    }
}
