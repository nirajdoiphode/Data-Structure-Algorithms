package LinkedList;
class Node{
 int data;
 Node next;
 public Node(int data1, Node ptr)
 {
     data=data1;
     next=ptr;
 }
 public Node(int data1)
 {
     data=data1;
     next=null;
 }
}



public class LinkedListDemo {
    public static Node arr2Ll(int arr[])
    {
        Node head=new Node(arr[0]);
        Node mover= head;
        for(int i=1;i<arr.length;i++)
        {
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    public static void main(String args[])
    {
        int arr[]={2,4,6,7,8};
        Node n=arr2Ll(arr);

        System.out.println(n);
    }
}

