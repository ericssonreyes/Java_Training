package ph.com.bpi.activity;
import java.util.Scanner;


/**
 * 
 */
public class Act4 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		// Create a Scanner object
		Scanner input = new Scanner(System.in);
		
		// Read user input
		System.out.print("Enter your age: ");
		int Inputage = input.nextInt();
		
	
		if (Inputage < 18) {
			System.out.print("Minor");
		}
		
		else 
			if (Inputage >= 18 && Inputage <= 59) {
			System.out.print("Adult");
		}
	    else {
			System.out.print("Senior");
			}
		
	}

}