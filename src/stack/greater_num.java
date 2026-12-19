package stack;
import java.util.*;
public class greater_num {
	    public static void main(String[] args) {
	        int arr[] = {5, 2, 8, 10};
	        int n = arr.length;

	        Stack<Integer> st = new Stack<>();
	        int result[] = new int[n];

	        for (int i = n - 1; i >= 0; i--) {

	            while (!st.isEmpty() && st.peek() <= arr[i]) {
	                st.pop();
	            }

	            if (st.isEmpty()) {
	                result[i] = -1;
	            } else {
	                result[i] = st.peek();
	            }

	            st.push(arr[i]);
	        }

	        for (int i = 0; i < n; i++) {
	            System.out.print(result[i] + " ");
	        }
	    }
	}

