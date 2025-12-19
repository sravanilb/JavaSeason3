package Map;

import java.util.HashMap;

public class HashMapDemo1 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> obj = new HashMap<Integer, String>();
		
		obj.put(100, "sravani");
		obj.put(101, "Gopi");
		obj.put(102, "Santosh");
		obj.put(103, "Chandu");
		
		System.out.println(obj);
		
		System.out.println("Gopi".hashCode());

	}

}
