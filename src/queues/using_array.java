package queues;
import java.util.*;
public class using_array {
int arr[]=new int[5];
int r=-1;
int f=0;
void enqueue(int value) {
	if(r==arr.length-1) {
		System.out.println("Queue Overflow");
		return ;
	}
	r++;
	arr[r]=value;
}
int dequeue() {
	if(f>r) {
		System.out.println("Queue underflow");
		return -1;
	}
	int data= arr[f];
	f++;
	return data;
}
void display() {
	if(f>r) {
		System.out.println("Queue is empty");
		return;
	}
	for(int i=f; i<=r;i++) {
		System.out.println(arr[i]);
	}
}
public static void main(String[] args) {
	using_array qq= new using_array();
	qq.enqueue(10);
	qq.enqueue(20);
	qq.enqueue(30);
	qq.dequeue();
	qq.display();
}
}
