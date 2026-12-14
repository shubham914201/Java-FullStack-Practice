package FinalRevision2.O;
public class LL {
	
    static Node head=null;
    static Node tail=null;
	  
    private class Node{
	private int value;
	private Node next;
	
	public Node(int value) {
		this.value=value;
	}
	public Node(int value, Node next) {
		this.value=value;
		this.next=null;
	}
   }
  
	public  void insertFirst(int value) {
		Node newNode =new Node(value);
		if(head==null) {
			head=newNode;
			tail=newNode;
		}else {

			newNode.next=head;
			head=newNode;
		}
	}
	  public void insertAtLast(int value) {
	      Node newNode=new Node(value);
	      if(tail==null) {
	    	  insertFirst(value);
	    	  return;
	      }else {
	    	  tail.next=newNode;
	    	  tail=newNode;
	      }
	    }
	  public void insertAtMid(int value,int index) {
		  Node temp=head;
		   for(int i=1;i<index;i++) {
			   temp=temp.next;
		  }
		   Node newNode=new Node(value,temp);
		   newNode.next=temp.next;
		   temp.next=newNode;
	  }
	
	public  void display() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.value+"->");
			temp=temp.next;
		}
//		System.out.print();
		System.out.print("null");
	}
   public static void main(String[] args) {
	   LL list=new LL();
	   list.insertFirst(1);
	   list.insertFirst(2);
	   list.insertFirst(3);
	   list.insertFirst(4);
	   list.insertFirst(5);
	   list.insertAtLast(1);
	   list.insertAtLast(2);
	   list.insertAtLast(3);
	   list.insertAtLast(4);
	   list.insertAtLast(5);
	   list.insertAtMid(10,3);
	   list.display();
}
}


