package binary_search_tree;
import java.util.*;
public class BST_validate {
static boolean isBST(Node root, Long min, Long max) {
	if(root==null) 
		return true;
	if(root.data<=min || root.data>=max)
		return false;
	return isBST(root.left,min, (long)root.data) && isBST(root.right, (long)root.data, max);
}
public static void main(String[] args) {
	Node root= new Node(50);
	root.left=new Node(30);
	root.right=new Node(70);
	root.left.left=new Node(20);
	root.left.right=new Node(40);
	root.right.left= new Node(60);
	root.right.right= new Node(80);
if(isBST(root,Long.MIN_VALUE, Long.MAX_VALUE)) {
	System.out.println("Valid BST");
}
else {
	System.out.println("Invalid BST");

}
}
}