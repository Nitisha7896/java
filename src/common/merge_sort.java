package common;

public class merge_sort {
	public static void main(String[] args) {
int []arr1= {1,2,3,4,5};
int []arr2= {6,7,8,9,10};
int []arr3= new int[arr1.length+ arr2.length];
int index = arr1.length;
for(int i=0; i<arr1.length; i++) {
	arr3[i]= arr1[i];
}
for(int j=0; j<arr2.length; j++) {
	arr3[index]= arr2[j];
	index++;
}
for(int i=0; i<arr3.length; i++) {
   System.out.println(arr3[i]);
}
}
}