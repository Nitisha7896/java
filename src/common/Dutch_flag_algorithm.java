package common;

public class Dutch_flag_algorithm {
	public static void main(String[] args) {
int arr[]= {2,2,1,2,3,2,2};
int left=0;
int right=arr.length-1;
int mid =0;
while(mid<=right) {
	if(arr[mid]==0) {
		int temp=arr[left];
		arr[left]=arr[mid];
		arr[mid]=temp;
		left++;
		mid++;
		
	}
	else if(arr[mid]==1) {
		mid++;
	}
	else if(arr[mid]==2){
		int temp=arr[mid];
		arr[right]=temp;
		right--;
	}
}
for(int i=0; i<arr.length; i++) {
	System.out.println(arr[i]);
}
}
}
