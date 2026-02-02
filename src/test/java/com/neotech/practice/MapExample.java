package com.neotech.practice;

import java.util.LinkedHashMap;
import java.util.Map;

public class MapExample {

	public static void main(String[] args) {
		
		//   Key     Value : Key supposed to be Unique
		Map<String, String> map = new LinkedHashMap<>();
		
		map.put("firstName", "Betul");
		map.put("lastName", "Karatas");
		map.put("age", "27");
		
		System.out.println(map);
		
		System.out.println(map.get("firstName"));
		System.out.println(map.get("age"));
		
		
		
		
	}

}
