package common;

public class duplicate_elements {
	public static void main(String[] args) {
		int arr[]= {15,18,18,19};
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[j]);
				}
			}
		}
	}
}
