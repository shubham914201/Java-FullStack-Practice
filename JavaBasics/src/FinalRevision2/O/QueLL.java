package FinalRevision2.O;

public class QueLL {
	private static Node head;
	private static Node tail;
	private class Node{
		private int data;
		private Node next;
	
		public Node(int data) {
			this.data=data;
		}
		public Node(int data, Node next) {
			this.data=data;
			this.next=null;
		}
	}
	public void addFirst(int data) {
		Node newNode = new Node(data);
		
		if(head==null) {
			head=tail;
			head=newNode;
			return;
		}else {
		newNode.next=head;
		head=newNode;
		}
	}
	public void display() {
		Node curr=head;
		if(head==null) {
			System.out.println("LL is empty");
		}
		while(curr!=null) {
			System.out.print(curr.data+"->");
			curr=curr.next;
		}
		System.out.println();
	}
	public static void main(String[] args) {
		QueLL ll = new QueLL();
		ll.addFirst(1);
		ll.addFirst(2);
		ll.addFirst(3);
		ll.addFirst(4);
		ll.addFirst(5);
		ll.display();
	}
}
