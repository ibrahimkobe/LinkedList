# Custom Singly Linked List in Java

A robust, from-scratch implementation of a Singly Linked List data structure in Java. This project demonstrates core computer science concepts including dynamic memory allocation, node pointer manipulation, and algorithmic efficiency.

## 🚀 Features

* **Dynamic Resizing:** Unlike standard arrays, this list grows and shrinks dynamically without needing memory reallocation.
* **Targeted Insertion & Deletion:** Add or remove nodes at the head, tail, or any specific index within the list.
* **Constant-Time Size Tracking:** The list size is continuously tracked via a dedicated attribute, making size lookups an instant $\mathcal{O}(1)$ operation.
* **Search Functionality:** Traverse the list to find the exact index of any specific integer.

---

## 📂 Project Structure

* `Node.java` — The blueprint for individual elements in the list. Stores the integer `data` and a `next` pointer.
* `LinkedList.java` — The core data structure containing all insertion, deletion, and utility methods.
* `Main.java` — A test suite demonstrating the list's capabilities and verifying all methods work in sequence.

---

## ⚡ Time Complexity (Big O)

| Operation | Best Case | Worst Case | Explanation |
| :--- | :--- | :--- | :--- |
| **Insert First** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | Instantly updates the head pointer. |
| **Insert Last** | $\mathcal{O}(n)$ | $\mathcal{O}(n)$ | Requires traversing the entire list to find the tail. |
| **Insert at Index** | $\mathcal{O}(1)$ | $\mathcal{O}(n)$ | Depends on the index; requires walking to `index - 1`. |
| **Delete First** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | Instantly bypasses the head node. |
| **Delete Last** | $\mathcal{O}(n)$ | $\mathcal{O}(n)$ | Requires traversing to the second-to-last node. |
| **Search** | $\mathcal{O}(1)$ | $\mathcal{O}(n)$ | $\mathcal{O}(1)$ if the item is at the head, $\mathcal{O}(n)$ if at the tail. |
| **Get Size** | $\mathcal{O}(1)$ | $\mathcal{O}(1)$ | Returns a pre-tracked integer. |

---

## 💻 Usage Example

```java
import linkedList.LinkedList;

public class Example {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertFirst(10);
        list.insertLast(30);
        list.insertAtposition(1, 20); 
        
        System.out.println("List size: " + list.getSize()); // Outputs: 3
        System.out.println("Index of 20: " + list.search(20)); // Outputs: 1
        
        list.print(); 
        // 10
        // 20
        // 30
    }
}
