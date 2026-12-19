package string;

import java.util.Arrays;

public class anagram {// for two strings- Same no.of characters and should contain same characters in any order including casing
	public static void main(String args[])
	{
		String s1= "listen";
		String s2= "silent";
		char[] a= s1.toCharArray();
		char[] b= s2.toCharArray();
		Arrays.sort(a);
		Arrays.sort(b);
		if(Arrays.equals(a, b)) {
			System.out.println("ANAGRAM");
		}
		else {
			System.out.println("Not Anagram");
		}
		}
}
