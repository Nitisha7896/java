package common;

public class xyz {
public static void main(String[] args) {
	int[] arr1= {10,20,30,40};
	int arr2[]= new int[arr1.length+1];
	int pos = 0;
	int value= 35;
	arr2[pos]=value;
	for(int i=0; i<arr1.length;i++) {
		arr2[i+1]=arr1[i];
	}
	for(int i =0; i<arr2.length; i++) {
		System.out.println(arr2[i]);
	}
}
}
