package java1;

import java.util.HashMap;
import java.util.Map;

public class occurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     String str="Hello World";
     str=str.replaceAll("\\s", "");
     
     Map<Character, Integer> charCountMap = new HashMap<>();
     
     for (char c : str.toCharArray()) {
         charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
     }

     for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
         System.out.println(entry.getKey() + " : " + entry.getValue());
     }
	}

}
