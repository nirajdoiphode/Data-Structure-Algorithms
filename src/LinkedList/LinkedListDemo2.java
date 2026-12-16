package LinkedList;

public class LinkedListDemo2 {

        public static class Node
        {
            int data;
            Node next;
            public Node(int data)
            {
                this.data=data;
                this.next=null;
            }
        }

        public static Node head;
        public static Node tail;

        public static void addFirst(int data)
        {   Node newNode=new Node(data);
            if(head==null)
            {
                head=tail=newNode;
            }
            newNode.next=head;
            head=newNode;
        }

        public static void main(String args[])
        {
            LinkedListDemo2 ll=new LinkedListDemo2();
            addFirst(10);
            addFirst(20);
            System.out.println(head.data);
            System.out.println((head.next).data);
            System.out.println("tail: "+tail.data);
        }


}
