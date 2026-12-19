package string;

public class count_characters {
	public static void main(String args[])
	{
		String s1= "Java";
		int count=0;
		for(int i=0; i<s1.length(); i++) {
	    	char ch = s1.charAt(i);
	    	if(ch>='A' && ch<='Z' || ch>='a' && ch<='z') {
	    		count++;
	    	}
		}
		System.out.println("Total Characters: "+ count);
		}
	}
