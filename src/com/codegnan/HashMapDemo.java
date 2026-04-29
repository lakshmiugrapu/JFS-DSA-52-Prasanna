package com.codegnan;
import java.util.HashMap;
import java.util.Map.Entry;

public class HashMapDemo {
			public static void main(String[] args) {
			HashMap<String, String> hMap = new HashMap<>();
			
			//put()
			hMap.put("29394949494","Ramesh"); //Entry
			hMap.put("39394949494","Lucky"); //Entry
			hMap.put("19394949494","Jikki"); //Entry
			hMap.put("59394949494","Bujji"); //Entry
			hMap.put("69394949494","Vinni"); //Entry
			
			System.out.println("hmap");
			
			System.out.println(hMap.keySet());
			System.out.println(hMap.values());
			
			
			for(Entry entry :hMap.entrySet()) {
				System.out.println("key: "+entry.getKey()+" "+"Value: "+entry.getValue());
			}
			
			
		}

	}



