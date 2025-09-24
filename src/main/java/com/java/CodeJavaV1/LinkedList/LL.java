package com.java.CodeJavaV1.LinkedList;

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

}
