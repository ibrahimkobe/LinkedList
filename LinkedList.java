package linkedList;

public class LinkedList {
private Node head;
private int size;

public LinkedList () {
	
	head = null;
	size = 0;
	
}

public void insertAtposition(int position, int value) {
	//Handle out-of-bounds positions
	if (position < 0 || position > size) {
        System.out.println("Invalid position!");
        return;
    }
    
    // Handle first or last position
    if (position == 0) {
        insertFirst(value);
        return;
    }
    if (position == size) {
        insertLast(value);
        return;
    }
    
    // Traverse to the node before the insertion point
    Node element = new Node(value);
    Node current = head;
    for (int i = 0; i < position - 1; i++) {
        current = current.getNext();
    }
    
    // To link the new node into the chain
    element.setNext(current.getNext());
    current.setNext(element);
    size++;
}

public void insertLast(int value) {
Node element = new Node(value);
if (isEmpty()) {
	insertFirst(value);
	return;
}
// loop to reach the last node
Node LastNode = head; // so the value doesn't change
//O(n) because of the loop to find the last element 
//The last element >> "element" with next = null
while (LastNode.getNext() != null) {
	LastNode = LastNode.getNext(); // Disadvantage of linked list: we have to point at every element in the list
}

LastNode.setNext (element); // If i knew the last node We would not need the while loop 
size++;

}

public void insertFirst(int value) {
	// create node
	Node element = new Node (value); 
	
	// how to link element to be the first element in the list
	if (isEmpty()) {
		
	head = element; // I can use this way only when the head is null (only first time doing insert) 
	}	
	else
	{
		// O(1)
		element.setNext(head); //element.next = head , to solve the private attribute problem
		head = element;
	}
	size++;
}

public void print() {
	
	Node tmp = head;
	
	while(tmp != null) { // i don't know the size so I'll use the while loop
		System.out.println(tmp.getData());
		tmp= tmp.getNext();
	}
}




public boolean isEmpty() {
	return head == null;
	
}
public void deleteFirst() {
	if(isEmpty()) {
		System.out.println("List is empty!");
		return;
	}
Node toBeHead = head.getNext();	
head.setNext(null); 
head = toBeHead;
	size--;
}

public void deleteLast() {
	
	if (isEmpty()) {
	    System.out.println("List is empty!");
	    return;
	}
	
	// If there is only one node in the list
	if (head.getNext() == null) {
	    head = null;
	    size--;
	    return;
	}
	
	//If there are multiple nodes, find the second-to-last node
	Node BeforeLast = head;
	// Look two nodes ahead. Stop when the node AFTER the next node is null.
	while (BeforeLast.getNext().getNext() != null) {
	    BeforeLast = BeforeLast.getNext();
	}

	// Disconnect the final node
	BeforeLast.setNext(null);
	size--;
}
public void deleteAtPosition (int position) {
	//Handle empty list
    if (position < 0 || position >= size || isEmpty()) {
        System.out.println("Invalid position or list is empty!");
        return;
    }
    
    //Handle edge cases
    if (position == 0) {
        deleteFirst();
        return;
    }
    if (position == size - 1) {
        deleteLast();
        return;
    }
    
    //Traverse to the node BEFORE the deletion point
    Node current = head;
    for (int i = 0; i < position - 1; i++) {
        current = current.getNext();
    }
    
    //Bypass the target node
    Node nodeToDelete = current.getNext();
    current.setNext(nodeToDelete.getNext());
    
    //Clean up the deleted node's pointer
    nodeToDelete.setNext(null);
    size--;
}

public int getSize() {
    return size; // O(1) 
}

public int search(int value) {
    Node current = head;
    int currentIndex = 0;
    
    while (current != null) {
        if (current.getData() == value) {
            return currentIndex; 
        }
        current = current.getNext();
        currentIndex++;
    }
    
    return -1; 
}

}
