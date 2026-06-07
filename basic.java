import java.util.Scanner;

class node{
    int data;
    node next;
    node(int data){
        this.data=data;
    }
}

public class basic {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        node a=new node(sc.nextInt());//head node
        node b=new node(sc.nextInt());
        node c=new node(sc.nextInt());
        node d=new node(sc.nextInt());
            //connect
         a.next=b;
         b.next=c;
         c.next=d;
         System.out.println(get(a,2));
        //   System.out.println(c.data);
        //   System.out.println(a.next.next.data);
          //displayrecursive(a);

    }

    //...........traversing..........
    // public static void display(node head) {
    //     node temp=head;
    //     while(temp!=null){
    //         System.out.print(temp.data+" ");
    //         temp=temp.next;
    //     }
    // }
    // public static void displayrecursive(node head) {
    //         if(head==null) return;
    //         else{
    //             System.out.print(head.data+" ");
    //             displayrecursive(head.next);//if this is above sout then reverse print
    //         }
            
    // }
    public static int get(node head,int idx){
        node temp=head;
       for(int i=0;i<idx;i++){
        temp=temp.next;
       }
        return temp.data;


    }
}
