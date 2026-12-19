package binary_tree;
//class Node{
	//int data;
	//Node left, right;
	//Node(int data){
		//this.data=data;
	//}
//}
public class balance_check {
	static int height(Node root) {
		if(root==null) {
			return 0;
		}
		int left= height(root.left);
		int right= height(root.right);
		if(left==-1 || right==-1) {
			return -1;
		}
			if (Math.abs(left-right)>1) {
				return -1;
			}
			return 1+ Math.max(left,right); 
		}
		public static void main(String[] args) {
			Node root=new Node(1);
			root.left=new Node(2);
			root.right=new Node(3);
			root.left.left=new Node(4);
			root.left.right=new Node(5);
			if(height(root)!=-1) {
			System.out.println("Balanced");
		}
			else {
				System.out.println("Not balanced");
			}
}
}