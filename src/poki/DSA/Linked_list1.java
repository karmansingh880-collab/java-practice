package poki.DSA;


class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
}
class LinkedList{
    Node head;
    void addFirst(int value){
        Node n=new Node(value);
        n.next=head;
        head=n;
    }
    void display(){
        Node cur=head;
        while(cur!=null){
            System.out.print(cur.data+" ");
            cur=cur.next;
        }
        System.out.println();
    }

    void deleteLinkedList(int value){
        Node cur=head;
        Node prev=null;
        while(cur!=null) {
            if (cur.data == value) {
                if(prev==null){
                    head=head.next;
                }else {
                    prev.next = cur.next;
                }
                cur = cur.next;

            }
            else {
                prev = cur;
                cur = cur.next;
            }
        }
    }
    void addlast(int value){


        Node cur=head;
        Node n=new Node(value);
        if(head==null){
            head=n;
            return;
        }

        while(cur.next!=null){
            cur=cur.next;
        }
        cur.next=n;

    }
}

public class Linked_list1 {
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);

        LinkedList LL=new LinkedList();
        LL.addFirst(10);
        LL.addFirst(20);
        LL.addFirst(30);
//        LL.display();
        LL.addlast(40);
        LL.display();
//        LinkedList L2 = new LinkedList();
//        L2.addlast(5);     // crashes: Cannot read field "next"
//        L2.display();
        LL.deleteLinkedList(20);
        LL.display();
    }
}
