package com.shubham.basics.QueueDS;
// import java.util.Queue;
 class Queue {
     
    int ar[]=new int[5];
    int front=0;
    int rear=-1;
   
    void enquque(int value){
        if(rear==ar.length-1)
        {
            System.out.println("quque is full");
        }else{
            rear++;
            ar[rear]=value;
            System.out.println(value+" inserted");
        }
    }

    void dequeque(){
        if(front>rear){
            System.out.println("empty ele");
        }else{
            System.out.println(ar[front]+"deleted ele");
            front++;
        }
    }
    void peek(){
        System.out.println(ar[front]+" peek ele");
    }

    void display(){
        int s=front; int l=rear;
        while(s<=l){
            System.out.print(ar[s]+" ");
            s++;
        }
        System.out.println();
    }
 }

public class Main{
    public static void main(String[] args) {
        Queue q=new Queue();
        q.enquque(10);
        q.enquque(20);
        q.enquque(30);
        q.enquque(40);
        q.enquque(50);
        q.enquque(60);
        q.display();
        q.peek();
        q.dequeque();
        q.dequeque();
        q.dequeque();
        q.dequeque();

        // System.out.println(q);
    }

}
