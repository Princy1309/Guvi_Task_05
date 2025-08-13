package question_2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListMethod {

	public static void main(String[] args) {
		
		List<String> Liststrings=Arrays.asList("abc","","bc","efg","abcd","","jkl");
		
		// Filter out empty strings
		 List<String> name =Liststrings.stream().filter(s -> !s.isEmpty()).collect(Collectors.toList());
		
		System.out.println(name);
		
		
	}

}
