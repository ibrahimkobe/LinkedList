package linkedList;

public class Node {
	
private int data;
private Node next; // 1 pointer - therefore , singly linked list

public Node (int data) {
	this.data = data;
	this.next= null;
}


public int getData() {
	return data;
}



public Node getNext() {
	return next;
}


public void setNext(Node next) {
	this.next = next;
}
}
