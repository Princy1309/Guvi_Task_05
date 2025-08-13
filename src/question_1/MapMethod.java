package question_1;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MapMethod {

	public static void main(String[] args) {
		
		// Creating a stream of strings
		Stream<String> name=Stream.of("aBc","d","ef");
		
		 // Using map() to convert each string to upperCase 
		List<String> str=name.map(String::toUpperCase).collect(Collectors.toList());
		
		System.out.println(str);
	}

}
