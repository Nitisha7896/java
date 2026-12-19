package string;

public class vowels {
		public static void main(String args[])
		{
			String s1= "listen";
			int res=0;
		    for(int i=0; i<s1.length(); i++) {
		    	char ch = s1.charAt(i);
		    	if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u') {
		    		res++;
		    		}
		    }
		    		System.out.println(res);
		}
}