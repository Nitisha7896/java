package dynamic_programming;

public class rob_max_profit {
public static void main(String[] args) {
	int arr[]= {1,3,5,7,9};
	int dp[]=new int[arr.length];
	dp[0]=arr[0];
	dp[1]=arr[1];
	dp[1]=Math.max(dp[0],dp[1]);
	for(int i=2; i<=arr.length-1;i++) {
		dp[i]=Math.max(dp[i-1],arr[ i]+dp[i-2]);
	}
	System.out.println(dp[arr.length-1]);
}
}
