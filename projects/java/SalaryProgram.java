//Programmer name: Remi Teniente
//Program Name: Salary Program
/*Goal with program: The user should be able to enter their salary in a year
 * and get the interest from different raises ex. 3%, 4%, and 5%.
 */
import java.util.Scanner;

public class SalaryProgram {
	public static void main(String[] args) {
//initializing variable
		double raise;
		
		Scanner input = new Scanner(System.in);
		

		// I am using a do while loop to repeat the process of asking for salary
		   do {
			System.out.print("Enter a salary: ");
			double salary = input.nextDouble();  
			if(salary == 0) {
				System.out.println("Good Bye!");
				break;
			}
			int year = 1;
			double percent = 3;
			while(year <= 4 && percent >= 3 && percent <= 5) {
			//calculating the percentage salary for the raise
			year--;
			double calculateRaise;
			double calculateSalary;
			calculateRaise = salary *(Math.pow((1 + percent / 100) , year ));				
			raise = calculateRaise * (percent / 100);
		    year++;
		    calculateSalary = salary *(Math.pow((1 + percent / 100) , year ));
		    
			// I used printf statements for formatting
			System.out.println("Raise rate: %" + percent);
			System.out.print("Year: " + year);
			System.out.printf(", Raise: $%,.2f" , raise);
			System.out.printf(", Salary: $%,.2f \n" , calculateSalary);
		    
			if(year == 4) {
			percent++;
			year = 0;
			}
			year++;
			}			

}while(true);
}	
}
