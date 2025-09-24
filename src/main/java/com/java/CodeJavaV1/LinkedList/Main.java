package com.java.CodeJavaV1.LinkedList;

import com.java.CodeJavaV1.LinkedList.DLL.DLL;
import com.java.CodeJavaV1.LinkedList.LL.LL;

public class Main {
    public static void main(String[] args) {
//        LL ll=new LL();
//        ll.insertFirst(10);
//        ll.insertFirst(20);
//        ll.insertFirst(30);
//        ll.insertLast(50);
//        ll.display();
//        ll.deleteLast();
//        ll.deleteFirst();
//        ll.deletePos(2);
//        ll.display();
//        ll.reverseLL();

        DLL dll=new DLL();
        dll.insertFirst(10);
        dll.insertFirst(20);;
        dll.insertFirst(30);
        dll.display();
        dll.insertLast(50);
        dll.display();
        dll.insertPos(2,100);
        dll.display();
    }
}
