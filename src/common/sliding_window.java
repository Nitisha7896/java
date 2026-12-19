package common;

public class sliding_window {
public static void main(String[] args) {
	int arr[]= {10,20,30,40,50};
	int k=3;
	int sum=0;
	for(int i=0; i<k; i++) {
		sum+=arr[i];
	}
	int max=sum;
	for(int i=k; i<arr.length; i++){
		sum=sum+arr[i]-arr[i-k];
		max=Math.max(max, sum);
	}
	System.out.println(max);

			}
}
