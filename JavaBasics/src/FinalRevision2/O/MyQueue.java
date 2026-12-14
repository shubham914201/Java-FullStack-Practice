package FinalRevision2.O;
class Node1
{
	int data;
	Node next;
}
class MyQueue
{
	static Node front,rear;
	MyQueue()
	{
      front=null;
      rear=null;
	}
	void enque(int ele)
	{
	    Node cur=new Node();
	    cur.data=ele;
	    cur.next=front;
	    System.out.println(ele+" data insert");
	    if(front==null)
	    {
	    front=cur;
	    }
        cur.next=rear;
        rear=cur;
	}
   void deque()
	{
	   if(front==null)
	   {
	   System.out.println("no element ");
	   return ;
	   }
	   System.out.println("remove element ="+front.data);
	   if(front==rear)
	   {
	      front=null;
	      rear=null;
	      return;
	   }
	   front=front.next;
	}
    void peek()
	{
	   if(front==null)
	   {
	   System.out.println("no element ");
	   return ;
	   }
	   System.out.println("top element ="+front.data);
	}
    void disp()
	{
	   if(front==null)
	   {
	   System.out.println("no element ");
	   return ;
	   }
	   Node temp=front;
	   while(temp!=null)
	   {
	     System.out.println(temp.data);
	     temp=temp.next;
	   }
	}
}
class Test2
{
	public static void main(String arg[])
	{
	    MyQueue m=new MyQueue();
	    m.enque(10);
	    m.enque(20);
	    m.enque(30);
	    m.enque(40);
	    m.deque();
	    m.peek();
	    m.disp();
	}
}