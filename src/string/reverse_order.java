package string;

public class reverse_order {
public static void main(String args[])
{
	String s= "Hello";
	
	for(int i=s.length()-1; i>=0;i--) {
		System.out.println(s.charAt(i));
	}
}
}

