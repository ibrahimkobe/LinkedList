package linkedList;

public class Main {
    
    public static void main(String[] args) { 
    	// 1. Create an object from your implemented LinkedList class.
        LinkedList list = new LinkedList();
     // 2. Apply all required operations and print after each.
        System.out.println("--- 1. Insert First (10) ---");
        list.insertFirst(10);
        list.print();
     // Current List: 10
        
        System.out.println("\n--- 2. Insert Last (30) ---");
        list.insertLast(30);
        list.print();
     // Current List: 10 -> 30
        System.out.println("\n--- 3. Insert At Position 1 (20) ---");
        list.insertAtposition(1, 20); 
        list.print();
     // Current List: 10 -> 20 -> 30
        
     // Adding one more at the end just to make the upcoming deletions clearer
        System.out.println("\n--- Insert Last (40) ---");
        list.insertLast(40);
        list.print();
        // Current List: 10 -> 20 -> 30 -> 40
        
        System.out.println("\n--- 4. Delete At Position 2 ---");
     // This should delete the '30' (Index 0 is 10, Index 1 is 20, Index 2 is 30)
        list.deleteAtPosition(2); 
        list.print();
     // Current List: 10 -> 20 -> 40
        
        System.out.println("\n--- 5. Delete Last ---");
     // This should delete the '40'
        list.deleteLast(); 
        list.print();
     // Current List: 10 -> 20
        
        System.out.println("\n--- 6. Delete First ---");
        list.deleteFirst(); 
        list.print();
     // Current List: 20
       
    } 
}