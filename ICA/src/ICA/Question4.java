package ICA;
import java.util.HashMap;
public class Question4 {

	public static void main (String[] args) {
		
		HashMap<Integer, String> myHashMap = new HashMap<>();
		
		myHashMap.put(1, "The Godfather");
		myHashMap.put(2, "Harry potter");
		myHashMap.put(3, "Intro to CS");
		myHashMap.put(4, "Intro to Biology");
		myHashMap.put(5, "Intro to Data science");
		System.out.println(myHashMap);

				System.out.println(myHashMap.containsKey(3));
				System.out.println(myHashMap.containsValue("The Godfather"));
				System.out.println(myHashMap.get(4));
				myHashMap.replace(5,"Intro to Math");
				System.out.println(myHashMap.remove(2));
				System.out.println(myHashMap);
			}

		



}



