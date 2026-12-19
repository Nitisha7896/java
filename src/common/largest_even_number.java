package common;

public class largest_even_number {
	public static void main() {
int arr[]= {15,16,18,19};
int max=arr[0];
for(int i=0; i<arr.length; i++) {
	if(arr[i]%2==0 && arr[i]>max) {
		max=arr[i];
	}
}
	System.out.println(max);
}
}