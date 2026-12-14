package com.shubham.basics.StackDS;

class Stack{
    int ar[]=new int[5];
    int top=-1;

    void push(int value){
        if(top==ar.length-1){
            System.out.println("stack is full");
        }else{
            top++;
            ar[top]=value;
            System.out.println(value+" inserted");
        }
    }
    void pop(){
        if(top==-1){
            System.out.println("stack is underflow");
        }else{
            System.out.println("remove element"+ar[top]);
            top--;
        }
    }

    void peek(){
        if(top==-1){
            System.out.println("stack is empty");
        }else{
            System.out.println("top ele in the stack is"+ar[top]);
        }
    }

   void display(){
    // int temp=top;
    //    if(temp==-1){
    //     System.out.println("no ele");
    //    }else{
    //     while(temp>=0){
    //          System.out.println(ar[temp]);

    //          temp--;
    //        }
    for(int i=top;i>=0;i--){
        System.out.println(ar[i]);
    }
}
   
   }

public class StackImplementation{
     public static void main(String[] args) {
        Stack st=new Stack();
            st.push(10);
            st.push(20);
            st.push(30);
            st.push(40);
            st.push(50);
            st.push(60);
            // st.pop();
            // st.pop();
            // st.pop();
            // st.pop();
            // st.pop();
            // st.pop();

            st.display();

     }
}