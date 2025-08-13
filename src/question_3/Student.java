package question_3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Student {

	

	public static void main(String[] args) {
		
		List<String> name= Arrays.asList("Alice", "Bob", "Ankit", "David", "Aarav","John", "Ayesha", "Steve", "Aman", "Chris");
	
		//Filter the Students
		List<String> student=name.stream().filter(s ->s.startsWith("A")).collect(Collectors.toList());
	
		System.out.println(student);
	
	
	
	}

}
