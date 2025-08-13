package question_4;


import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class DateTime {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// Get user's input
		System.out.println("Enter your birthdate(yyyy-mm-dd): ");
		
		String inputDate=sc.nextLine();

		
		LocalDate birthDate=LocalDate.parse(inputDate);
		
		LocalDate currentDate = LocalDate.now();
		
		
		// calculates their age
		Period p = Period.between(birthDate, currentDate);
		
		System.out.println("Your age is:"+p.getYears()+" years,"+p.getMonths()+" months,"+p.getDays()+" days.");
		
		
		sc.close();
	}

}
