import java.util.Scanner;

class Node {
	int data;
	Node next;
	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class Main {
	Node head;
	void insertAtEnd(int data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;
			return;
		}
		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}

	void insertAtBeginning(int data) {
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
	}

	void insertAtPosition(int data, int position) {
		if (position == 0) {
			insertAtBeginning(data);
			return;
		}
		Node newNode = new Node(data);
		Node temp = head;
		for (int i = 0; i < position - 1 && temp != null; i++) {
			temp = temp.next;
		}
		if (temp == null) return;
		newNode.next = temp.next;
		temp.next = newNode;
	}

	void deleteFromBeginning() {
		if (head == null) return;
		head = head.next;
	}

	void deleteFromEnd() {
		if (head == null) return;
		if (head.next == null) {
			head = null;
			return;
		}
		Node temp = head;
		while (temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
	}

	void deleteFromPosition(int position) {
		if (head == null) return;
		if (position == 0) {
			head = head.next;
			return;
		}
		Node temp = head;
		for (int i = 0; i < position - 1 && temp.next != null; i++) {
			temp = temp.next;
		}
		if (temp.next == null) return;
		temp.next = temp.next.next;
	}

	void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {
		Main list = new Main();
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter number of elements: ");
		int n = sc.nextInt();

		System.out.println("Enter " + n + " elements:");
		for (int i = 0; i < n; i++) {
			int val = sc.nextInt();
			list.insertAtEnd(val);
		}

		while (true) {
			System.out.println("\n1. Insert at beginning\n2. Insert at end\n3. Insert at position\n4. Delete from beginning\n5. Delete from end\n6. Delete from position\n7. Display\n8. Exit");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				int begVal = sc.nextInt();
				list.insertAtBeginning(begVal);
				break;
			case 2:
				int endVal = sc.nextInt();
				list.insertAtEnd(endVal);
				break;
			case 3:
				int posVal = sc.nextInt();
				int pos = sc.nextInt();
				list.insertAtPosition(posVal, pos);
				break;
			case 4:
				list.deleteFromBeginning();
				break;
			case 5:
				list.deleteFromEnd();
				break;
			case 6:
				int delPos = sc.nextInt();
				list.deleteFromPosition(delPos);
				break;
			case 7:
				list.display();
				break;
			case 8:
				return;
			}
		}
	}
}