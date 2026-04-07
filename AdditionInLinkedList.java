class Node {

	int data;
	Node next;

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class AdditionInLinkedList {

	static Node head; 

	public static void add(int data) {
		Node newNode = new Node(data); // Object creation(Node created)

		// Intial step when LL is empty
		if (head == null) {
			head = newNode;
			return;
		}

		Node currentNode = head;

		while (currentNode.next != null) {
			currentNode = currentNode.next;
		}

		currentNode.next = newNode;
	}

	public static void print() {
		if(head==null){
			System.out.println("Linked List is empty");
			return;
		}
		
		Node currentNode = head;

		while (currentNode != null) {
			System.out.print(currentNode.data + " -> ");
			currentNode = currentNode.next;
		}

		System.out.println("null");
	}

	public static void main(String[] args) {

		add(10);
		add(20);
		add(30);
		add(40);
		add(50);

		print();
	}
}