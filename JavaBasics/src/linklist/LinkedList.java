package linklist;
class Node1{
     int data;
     Node1 next;
     
     Node1(int data, Node1 next){
    	 this.data=data;
    	 this.next=next;
     }
     Node1(int data){
    	 this.data=data;
    	 this.next=null;
     }
}
public class LinkedList {
	private static Node1 convertArrToLL(int arr[]) {
		if(arr.length==0) {
			return null;
		}
		
        Node1 head=new Node1(arr[0]);
		Node1 mover=head;
		for(int i=1;i<arr.length;i++) {
			Node1 temp=new Node1(arr[i]);
			mover.next=temp;
			mover=mover.next;
		}
		return head;
	}
	
	private static int length(Node1 head) {
		Node1 temp=head; int cnt=0;
		while(temp!=null) {
			cnt++;
			temp=temp.next;
		}
		return cnt;
	}
	
	private static void print(Node1 head) {
		Node1 temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.print("null");
	}
	private static int checkIfPresent(Node1 head, int val) {
		Node1 temp=head;
		while(temp!=null) {
			if(temp.data==val) {
			return 1;
			}
			temp=temp.next;
		}
		return 0;
	}
	
	private static Node1 removeHead(Node1 head) {
		if(head==null) {
			return head;
		}
		head=head.next;
		return head;
	}
	
	private static Node1 removeTail(Node1 head) {
		if(head==null||head.next==null) {
			return head;
		}
		Node1 temp=head;
		while(temp.next.next!=null) {
		temp=temp.next;
		}
		temp.next=null;
		return head;
	}
	
	private static Node1 removeKthNode1(Node1 head, int k) {
	    if(head==null) {
	    	return head;
	    }
	    if(k==1) {
	    	head=head.next;
	    	return head;
	    }
		int cnt=0;Node1 temp=head; Node1 prev=null;
		while(temp!=null) {
			cnt++;
			if(cnt==k) {
				prev.next=prev.next.next;
				break;
			}
			prev=temp;
			temp=temp.next;
		}
		return head;
	}
	
	private static Node1 removeVal(Node1 head, int val) {
		
		if(head==null) {
			return head;
		}
		if(head!=null&&head.data==val) {
			head=head.next;
		}
		Node1 temp=head;
		while(temp!=null&&temp.next!=null) {
			if(temp.next.data==val) {
				temp.next=temp.next.next;
			}
			temp=temp.next;
		
		}
		return head;
	}
	private static Node1 addAtFirst(Node1 head,int element) {
		Node1 temp=head;
		Node1 newNode1=new Node1(element);
		if(head==null) {
			head= newNode1;
		}else {
			newNode1.next=head;
			head=newNode1;
		}
		return head;
	}
	private static Node1 addFirst(Node1 head,int element) {

		Node1 newNode1=new Node1(element,head);
		return newNode1;
	}
	private static Node1 addAtLast(Node1 head,int element) {
		Node1 temp=head;
		Node1 newNode1=new Node1(element);
		
		if(head==null) {
			head=newNode1;
		}else {
		while(temp.next!=null) {
			temp=temp.next;
		}
			temp.next=newNode1;
			newNode1.next=null;
		}
		return head;
	}
	private static Node1 addAtAnyPos(Node1 head, int pos, int element) {
	    Node1 newNode1 = new Node1(element);
	    
	    // Case 1: Insert at head (pos == 1)
	    if (pos == 1) {
	        newNode1.next = head;
	        return newNode1;  // The new head of the list
	    }

	    Node1 temp = head;
	    int cnt = 1; // Position starts from 1
	    Node1 prev = null;
	    
	    // Traverse the list to reach the position (pos-1)
	    while (temp != null && cnt < pos) {
	        prev = temp;
	        temp = temp.next;
	        cnt++;
	    }

	    // If position is beyond the last node, append at end
	    if (prev != null) {
	        prev.next = newNode1;
	        newNode1.next = temp; // temp might be null (end of list)
	    }

	    return head; // Return the updated list
	}
public static void main(String[] args) {
	int arr[]= {1,2,3,4};
//	Node1 newNode1=new Node1(arr[3]);
//	System.out.println(newNode1.data);
	Node1 head=convertArrToLL(arr);
	if(head==null) {
		System.out.println("empty list");
	}else {
		System.out.println(head.data);
	}
	System.out.println();
	System.out.println("size of linkedList: "+length(head));
//	System.out.println(checkIfPresent(head,20));
	
//	head=removeHead(head);
//	print(head);
	
//	head=removeTail(head);
//	print(head);
	
//	head=removeVal(head,2);
//	print(head);
	
	
//	head=addAtFirst(head,6);
//	head=addAtLast(head,7);
//	print(head);
	
	head=addAtAnyPos(head,3,10);
	print(head);
	
//	head=addFirst(head,10);
//	print(head);
	
}
}
