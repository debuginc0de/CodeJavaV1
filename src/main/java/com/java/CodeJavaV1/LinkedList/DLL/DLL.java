package com.java.CodeJavaV1.LinkedList.DLL;

public class DLL {
    private Node head;

    public void insertFirst(int val){
        Node node= new Node(val);
        node.next=head;
        node.prev=null;
        if (head!=null){
            head.prev=node;
        }
        head=node;
    }

    public void display() {
        Node node = head;
        Node last = null;
        while (node != null) {
            System.out.print(node.data + " <-> ");
            last = node;
            node = node.next;
        }
        System.out.println("END");
    }

    public void insertLast(int val){
        Node node=new Node(val);
        Node last=head;
        if(head==null){
            node.prev=null;
            head=node;
            return;
        }
        while (last.next!=null){
            last=last.next;
        }
        last.next=node;
        node.prev=last;

    }

    public void insertPos(int index,int val){
        Node temp=head;

        int i=0;
        while (i<index-1){
            temp=temp.next;
            i++;
        }
        Node node=new Node(val);
        node.next=temp.next;
        node.prev=temp;
        temp.next=node;
        if (node.next!=null){
            node.next.prev=node;
        }
    }
}
