package recursion;

import java.util.*;

public class sum_of_subset {
static void subsets(int arr[],int index,ArrayList<Integer>ans) {
	if(index==arr.length) {
		System.out.println(ans);
		return;
	}
	ans.add(arr[index]);
	subsets(arr,index+1,ans);
	ans.remove(ans.size()-1);
	subsets(arr,index+1,ans);
}
public static void main(String [] args) {
	int[] arr= {1,2,3};
	ArrayList<Integer>ans=new ArrayList<>();
	subsets(arr, 0,ans);
	}
}
