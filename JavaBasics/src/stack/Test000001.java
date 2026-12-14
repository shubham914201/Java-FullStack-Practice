package stack;
	class Node
	{
		int data;
		Node next;
	}
	class MyStack
	{
		static Node top;
		MyStack()
		{
	      top=null;
		}
		void push(int ele)
		{
		    Node cur=new Node();
		    cur.data=ele;
		    cur.next=top;
		    System.out.println(ele+" data insert");
	        top=cur;
		}
	   void pop()
		{
		   if(top==null)
		   {
		   System.out.println("no element ");
		   return ;
		   }
		   System.out.println("remove element ="+top.data);
		   top=top.next;
		}
	    void peek()
		{
		   if(top==null)
		   {
		   System.out.println("no element ");
		   return ;
		   }
		   System.out.println("top element ="+top.data);
		}
	    void disp()
		{
		   if(top==null)
		   {
		   System.out.println("no element ");
		   return ;
		   }
		   Node temp=top;
		   while(temp!=null)
		   {
		     System.out.println(temp.data);
		     temp=temp.next;
		   }
		}
	}
	class Test000001
	{
		public static void main(String arg[])
		{
		    MyStack m=new MyStack();
		    m.push(10);
		    m.push(20);
		    m.push(30);
		    m.push(40);
		    m.pop();
		    m.peek();
		    m.disp();
		}
	}
