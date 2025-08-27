package ICA;
import java.util.LinkedList;
import java.util.Queue;
import java.util.PriorityQueue;
public class Question3 {
	public static void main (String[] args) {
		LinkedList<String> myLinkedList = new LinkedList<>();
		myLinkedList.push("Order 1: Pizza");
		myLinkedList.push("Order 2: Pasta");
		myLinkedList.push("Order 3: Burger");
		myLinkedList.push("Order 5: Salad");
		System.out.println(myLinkedList);
		myLinkedList.add("Order 4: Sushi");
		myLinkedList.remove("Order 2: Pasta");	
		myLinkedList.offerFirst("Order 0: Drinks");
		myLinkedList.offerLast("Order 6: Dessert");
		System.out.println("The first element is: " +myLinkedList.peekFirst());
		System.out.println("The index of order 5 Salad is: " +myLinkedList.indexOf("Order 5: Salad"));
		System.out.println("The first element is: " +myLinkedList.peekLast());
		System.out.println(myLinkedList);
	}

}
