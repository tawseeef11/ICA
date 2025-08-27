package ICA;
import java.util.PriorityQueue;
import java.util.Queue;


public class Question2c {	public static void main(String[] args) {
		
		Queue<Integer> mypriorityqueue = new PriorityQueue<>();
		
		mypriorityqueue.offer(10);
		mypriorityqueue.offer(5);
		mypriorityqueue.offer(20);
		mypriorityqueue.offer(15);
		mypriorityqueue.offer(45);
		
		while (!mypriorityqueue.isEmpty()) {
			System.out.println(mypriorityqueue.poll());
}
}}

