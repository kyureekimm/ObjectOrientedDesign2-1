import java.util.*;
public class Practice_72 {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("Milk");
		set.add("Bread");
		set.add("Butter");
		set.add("Cheese");
		set.add("Ham");
		set.add("Ham");

		//1
		System.out.println(set.toString());
		
		//2
		System.out.print("[");
		for(String s : set) {
			System.out.print(s + ", ");
		}
		System.out.print("]");
		System.out.println();
		
		//3
		
		Iterator<String> it = set.iterator();
		System.out.print("[");
		while(it.hasNext()) {
			String s = it.next();
			System.out.print(s + ", ");
		}
		System.out.print("]");
		System.out.println();
		
		
		//4
		int count = 0;
        System.out.print("[");
        for (String s : set) {
            count++;
            if (count != set.size()) {
                System.out.print(s + ", ");
            }
            else if (count == set.size()) {
                System.out.print(s);
            }
        }
        System.out.println("]");
		
	}

}
