package ICA;
import java.util.LinkedList;
import java.util.Queue;
public class Question2b {
	public static void main (String[] args) {
				
				Queue<Integer> myqueue = new LinkedList<>();
				myqueue.offer(10);
				myqueue.offer(5);
				myqueue.offer(20);
				myqueue.offer(15);
				myqueue.offer(45);
				
				System.out.println(myqueue.poll());
				System.out.println(myqueue.element());
				System.out.println(myqueue);


		}
		
	}

