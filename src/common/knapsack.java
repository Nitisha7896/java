package common;

public class knapsack {
	public static void main(String[] args) {
		int []arr= {1,2,3,4,5};
		int target= 4;
		int left=0;
		int right=arr.length-1;
		while(left< right) {
			int	sum= arr[left]+arr[right];
			if(sum==target) {
				System.out.println(arr[left] + " " + arr[right]);
				break;
			}
			else if(sum< target) {
				left++;
			}
			else {
				right --;
			}
		}
}
}