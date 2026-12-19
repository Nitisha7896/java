package recursion;

public class reverse_of_digits {
	static int rev(int n,int result) {
		if(n==0) {
			return result;
		}
		int digit=n%10;
		result= result*10+digit;
		return rev(n/10,result);
}
	public static void main(String[] args) {
		System.out.println(rev(123,0));
	}
}