package string;

public class palindrome {
	public static void main(String args[])
	{
		String s= "MAM";
		String rev="";
		for(int i=s.length()-1; i>=0;i--) {
			rev= rev+ s.charAt(i);
		}
		if(s.equals(rev)) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
}
}