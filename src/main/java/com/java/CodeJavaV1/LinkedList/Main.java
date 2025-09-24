package com.java.CodeJavaV1.LinkedList;

public class Main {
    public static void main(String[] args) {
        LL ll=new LL();
        ll.insertFirst(10);
        ll.insertFirst(20);
        ll.insertFirst(30);
        ll.insertLast(50);
        ll.display();
        ll.deleteLast();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.display();
    }
}
