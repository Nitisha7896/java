package linked_list;
import java.util.Scanner;
public class delete_node_from_end {
	static class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
			this.next=null;
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		Node head= null;
		for(int i=0; i<n;i++) {
			int value= sc.nextInt();
			Node newNode=new Node(value);
			if(head==null) {
			head=newNode;
			}
			else {
				Node temp=head;
				while(temp.next!=null) {
				temp=temp.next;
			}
			temp.next=newNode;
		}
	}
	int value=sc.nextInt();
	Node newNode=new Node(value);
	if(head==null)
	{
		head=newNode;
	}
	else {
		Node temp=head;
		while(temp.next!=null)
		{
			temp=temp.next;
		}
		temp.next=newNode;
	}
	Node temp=head;
	while(temp!=null) {
		System.out.println(temp.data+" ");
		temp=temp.next;
	}
	sc.close();	
			}
			}
