package recursion;

public class sum_of_n_natural_nos {
static int sum1(int n) {
	if(n==0) {
		return 0;
	}
	return n+ sum1(n-1);
}
public static void main(String[] args) {
	System.out.println(sum1(5));
}
}
