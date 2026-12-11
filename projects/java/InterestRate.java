//Programmer Name: Remi Teniente
//Project Name: Calculating Loan Payments
//Summary: Using the formula given I will calculate the interest of a fixed loan
import java.util.Scanner;
public class InterestRate{
    public static void main(String[] args) {
    	//Inputing the System.in in order to take information from user
    	Scanner in = new Scanner(System.in);
    	/*In this series of print statements I am grabbing the information
    	 * needed in order to calculate the total and interest
    	 */
    	System.out.print("Enter Monthly Interest Rate in decimal form:");
    	double interestRate = in.nextDouble();
    	// Also I am applying variable with the double function in order to store the input
    	double interestRatePercent = interestRate * 100;
    	
    	System.out.print("Enter loan amount:");
    	double loanAmount= in.nextDouble();
    	
    	System.out.print("Enter number of payment:");
    	double numberOfPayments = in.nextDouble();
    	// I am beginning the calculations here I start from the top of the fraction in formula
    	double firstStepTop = Math.pow(1+interestRate,numberOfPayments);
    	//Using the Math.pow in order raise a part of the equation to another
    	double secondStepTop = firstStepTop * interestRate ;
    	// I am now beginning to calculate the bottom half of the fraction
    	double thirdStepBottom = (1 + interestRate);
    	
    	double fourthStepBottom = Math.pow(thirdStepBottom,numberOfPayments) -1 ;
    	// I am again using the Math.pow function to bring the variable to the power of number of payments
    	double PMT = loanAmount * (secondStepTop / fourthStepBottom );
    	// I will get the monthly payment total and use it to solve for the total paid on the loan
    	double totalPaidBack = PMT * numberOfPayments;
    	// this series of print statements are majorly for formality to make sure the output looks formatted
        System.out.println("Loan Summary");
        
        System.out.println("============");        
       
    	System.out.printf("Loan Amount:$%,.2f",loanAmount );
    	// I use the ,.2f in order to limit the decimal places and add commas to the end product 
    	System.out.println("\nMonthly interest rate:"+interestRatePercent + "%");
    	
    	System.out.printf("Number of payments:%,.2f",numberOfPayments);
    	
    	System.out.printf("\nMonthly Payment:$%,.2f",PMT);
    	
    	System.out.printf("\nAmount Paid Back:$%,.2f",totalPaidBack );
    	
    	double interestOnly = totalPaidBack - loanAmount ;
    	/* Here I did struggle an abnormal amount to find the interest paid purely because I 
    	assumed that it would be complicated the answer was right in front of me the whole time
    	I just had to take the principal amount and subtract from the total with interest
    	*/
    	System.out.printf("\nInterest Paid:$%,.2f",interestOnly );
    	
    	
    	
    }
    	
}	
