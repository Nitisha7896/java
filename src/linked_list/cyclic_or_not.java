package linked_list;
import java.util.Scanner;
public class cyclic_or_not {
	class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
			this.next=null;
		}
	}
	public class detect_cycle{
		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			int n= sc.nextInt();
		Node head= null;
		Node tail= null;
		Node[] nodes = new Node[n];
		for(int i=0; i<n; i++) {
			int value=sc.nextInt();
			
		Node newNode=new Node(value);
			nodes[i]=newNode;
			if(head==null) {
				head= newNode;
				tail=newNode;
			}
			else {
				tail.next=newNode;
				tail=newNode;
			}
		}
		//Position where cycle should connect
		int pos= sc.nextInt();
		if(pos>=0 && pos<n) {
			tail.next=nodes[pos];
		}
		Node slow = head;
		Node fast = head;
		boolean hasCycle = false; //logic
		while(fast!= null && fast.next!=null) {
			slow = slow.next;
			fast= fast.next.next;
			if(slow==fast) {
				hasCycle = true;
				break;
			}
		}
		if(hasCycle) {
			System.out.println("Cycle detected");
		}
		else {
			System.out.println("No Cycle");
		}
		}
	}
}
