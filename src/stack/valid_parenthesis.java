package stack;
import java.util.*;
public class valid_parenthesis {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	String s= sc.nextLine();
	Stack<Character> st= new Stack<>();
	boolean valid = true;
	for(int i=0; i<s.length();i++) {
		char ch = s.charAt(i);
		if(ch=='('|| ch=='{'|| ch=='[') {
			st.push(ch);
		}
		else {
			if(st.isEmpty()) {
				valid=false;
				break;
			}
			char top=st.pop();
			if(ch==')' && top!='(') {
				valid=false;
				break;
			}
			if(ch=='}' && top!='{') {
				valid=false;
				break;
			}
		}
	}
	if(!st.isEmpty()) {
		valid=false;
	}
	System.out.println(valid);
	sc.close();
}
}
