package linklist;
class Node{
	
	int data;
	Node next;
	Node back;
	 Node(int data, Node next, Node back){
    	 this.data=data;
    	 this.next=next;
    	 this.back=back;
     }
     Node(int data){
    	 this.data=data;
    	 this.next=null;
    	 this.back=null;
     }

}

class DLinkedList {
	
	private static Node convertArr2DLL(int arr[]) {
		Node head=new Node(arr[0]);
		Node prev=head;
		
		for(int i=1;i<arr.length;i++) {
			Node temp=new Node(arr[i],null,prev);
			prev.next=temp;
			prev=temp;
		}
		return head;
	}
    private static Node deleteHead(Node head){
    	Node prev=head;
    	head=head.next;
    	head.back=null;
    	prev.next=null;
    	
    	return head;
   } 
    
    private static Node deleteTail(Node head){
    	Node tail=head;
    	
    	if(head==null|| head.next==null) {
    		return null;
    	}
    	while(tail.next!=null) {
    		tail=tail.next;
    	}
    	Node newTail=tail.back;
    	newTail.next=null;
    	tail.back=null;
    	
    	return head;
   } 
    private	static void print(Node head) {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.println("null");
	}
	
public static void main(String[] args) {
	int arr[]= {2,5,9,8};
	
	Node head=convertArr2DLL(arr);
//	print(head);
//	head=deleteHead(head);
//	print(head);
	head=deleteTail(head);
	print(head);
}
}
