package linklist;
public class LL {
	class Node{
		int data;
		Node next;
		public Node(int data) {
			this.data=data;
			this.next=null;
		}
	}
	static Node head=null;
	static Node tail=null;
	public void addAtStart(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			
		}
		else {
			Node temp=head;
			head=newNode;
			head.next=temp;
		}
	}
	
	public void addAtEnd(int data) {
		Node newNode=new Node(data);
		Node temp=head;
		if(head==null) {
			head=newNode;
		}
		while(temp.next!=null){
		    temp=temp.next;
		}
		 temp.next=newNode;
	}
	public void delAtFirst() {
//		Node temp=head;
		if(head==null) {
			System.out.println("LL is empty");
		}
		else
		{
		 if(head!=tail){
			head=head.next;
		}
		 else {
			 head=tail=null;
		 }
	}
	}
	public void delAtEnd() {
		Node temp=head;
		if(temp==null) {
		     System.out.println("LL is empty");
		}
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		temp.next=null;
	}
	public void display() {
		Node curr=head;
		
		if(head==null) {
			System.out.println("LinkedList is empty");
		}
		//  if not null , then 
		
		while(curr!=null) {
			System.out.print(curr.data+"-->");
			curr=curr.next;
		}
		System.out.print("null");
		System.out.println();
	}
	
	public static void main(String[] args) {
		LL ll=new LL();
		
		ll.addAtStart(1);
		ll.addAtStart(2);
		ll.addAtStart(3);
		ll.addAtStart(4);
		ll.addAtStart(5);
		
		ll.addAtEnd(6);
		ll.addAtEnd(7);
		ll.addAtEnd(8);
		ll.addAtEnd(9);
		ll.addAtEnd(10);
		ll.delAtEnd();
		ll.delAtFirst();
		ll.display();
	}

}
