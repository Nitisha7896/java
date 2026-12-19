package string;

public class ferquency_of_char_in_string {
public static void main(String [] args) {
	String s1= "HeLLo ";
	char [] arr= s1.toCharArray();
	int count =1;
	int count2=1;
	for(int i=0; i<=s1.length();i++) {
		for(int j=i+1; j<s1.length(); j++) {
		if(arr[i]==arr[j]) {
			count++;
			System.out.println(arr[i] +" " + count);
		}
		else {
			System.out.println(arr[i] +" "+ count2);
	}
	}
}
}
}

