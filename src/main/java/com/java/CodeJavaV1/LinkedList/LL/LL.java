package com.java.CodeJavaV1.LinkedList.LL;



public class LL {
    private Node head;
    private Node tail;
    private int size;
    public LL(){
        this.size=0;
    }


    public void insertFirst(int val){
        Node new_node=new Node(val);
        new_node.next=head;
        head=new_node;

        if (tail==null){
            tail=head;
        }
        size++;
    }

    public void insertLast(int val){
        Node newNode=new Node(val);
        tail.next=newNode;
        tail=newNode;
        size++;

        if (tail==null){
            insertFirst(val);
            return;
        }
    }

    public void insertPos(int val,int index){
        if (index==0){
            insertFirst(val);
            return;
        }
        if (index==size){
            insertLast(val);
            return;
        }
        Node temp=head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        Node node=new Node(val);
        node.next=temp.next;
        temp.next=node;
        size++;
    }

    public void display(){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("End");
    }

    public int deleteFirst(){
        int val=head.data;
        head=head.next;


        if (head==null){
            tail=null;
        }
        size--;
        return val;
    }

    public int deleteLast(){
        Node temp=head;
        while (temp.next!=tail){
            temp=temp.next;
        }
        int val=tail.data;
        temp.next=null;
        tail=temp;
        size--;
        return val;
    }

    public int deletePos(int index){
        if (index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        int i=0;
        Node temp=head;
        while (i<index-1){
            temp=temp.next;
            i++;
        }
        int val=temp.next.data;
        temp.next=temp.next.next;
        size--;
        return val;
    }

    public void reverseLL(){

        Node prev=null;
        Node curr=head;
        //Node next;
        while (curr!=null){
            Node temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        //return prev;
    }

}
